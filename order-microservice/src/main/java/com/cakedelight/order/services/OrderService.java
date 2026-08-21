package com.cakedelight.order.services;

import com.cakedelight.order.dtos.*;
import com.cakedelight.order.models.Order;
import com.cakedelight.order.models.OrderItem;
import com.cakedelight.order.repositories.OrderRepositories;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepositories orderRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Value("${cake.catalog.service.url}")
    private String catalogServiceUrl;

    @Value("${rabbitmq.exchange.name}")
    private String exchangeName;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    public OrderResponseDTO createOrder(OrderRequestDTO request) {
        Order order = new Order();
        order.setCustomerName(request.getCustomerName());
        order.setCustomerEmail(request.getCustomerEmail());

        double grandTotal = 0.0;

        for (OrderItemDTO itemDto : request.getItems()) {
            // Cross-Service REST Call to Cake Catalog Microservice
            String url = catalogServiceUrl + "/" + itemDto.getCakeId();
            CakeDTO cake = restTemplate.getForObject(url, CakeDTO.class);

            if (cake == null) {
                throw new RuntimeException("Cake not found with ID: " + itemDto.getCakeId());
            }

            OrderItem item = new OrderItem();
            item.setCakeId(cake.getId());
            item.setCakeName(cake.getName());
            item.setUnitPrice(cake.getPrice());
            item.setQuantity(itemDto.getQuantity());

            double subtotal = cake.getPrice() * itemDto.getQuantity();
            item.setSubtotal(subtotal);

            grandTotal += subtotal;
            order.addItem(item);
        }

        order.setTotalPrice(grandTotal);
        Order savedOrder = orderRepository.save(order);

        // --- Publish Verified Order Event to RabbitMQ ---
        OrderPlacedEvent event = new OrderPlacedEvent(
                savedOrder.getId(),
                savedOrder.getCustomerName(),
                savedOrder.getCustomerEmail(),
                savedOrder.getTotalPrice()
        );
        rabbitTemplate.convertAndSend(exchangeName, routingKey, event);
        System.out.println("ORDER SERVICE: Validated and Published OrderPlacedEvent for Order #" + savedOrder.getId());

        return convertToResponseDTO(savedOrder);
    }

    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public Optional<OrderResponseDTO> getOrderById(Long id) {
        return orderRepository.findById(id).map(this::convertToResponseDTO);
    }

    private OrderResponseDTO convertToResponseDTO(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId());
        dto.setCustomerName(order.getCustomerName());
        dto.setCustomerEmail(order.getCustomerEmail());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setStatus(order.getStatus());
        dto.setOrderDate(order.getOrderDate());

        List<OrderItemDTO> itemDtos = order.getItems().stream().map(item -> {
            OrderItemDTO itemDto = new OrderItemDTO();
            itemDto.setCakeId(item.getCakeId());
            itemDto.setCakeName(item.getCakeName());
            itemDto.setQuantity(item.getQuantity());
            itemDto.setUnitPrice(item.getUnitPrice());
            itemDto.setSubtotal(item.getSubtotal());
            return itemDto;
        }).collect(Collectors.toList());

        dto.setItems(itemDtos);
        return dto;
    }
}
