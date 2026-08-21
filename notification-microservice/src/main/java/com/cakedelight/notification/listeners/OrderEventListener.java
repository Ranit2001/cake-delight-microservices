package com.cakedelight.notification.listeners;

import com.cakedelight.notification.dtos.OrderPlacedEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {

    @Autowired(required = false)
    private JavaMailSender mailSender;

    @RabbitListener(queues = "${rabbitmq.queue.name}")
    public void handleOrderPlacedEvent(OrderPlacedEvent event) {
        try {
            System.out.println("NOTIFICATION SERVICE: Received RabbitMQ event for Order #" + event.getOrderId());

            if (mailSender != null) {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(event.getCustomerEmail());
                message.setSubject("Cake Delight - Order Confirmation #" + event.getOrderId());
                message.setText("Hi " + event.getCustomerName() + ",\n\nThank you for your order!\nTotal Charged: $"
                        + event.getTotalPrice() + "\n\nYour cakes are being prepared!");

                mailSender.send(message);
                System.out.println("REAL EMAIL DELIVERED TO: " + event.getCustomerEmail());
            } else {
                System.out.println("MOCK EMAIL DISPATCH: " + event.getCustomerEmail());
            }

        } catch (Exception e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
}