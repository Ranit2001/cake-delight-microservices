package com.cakedelight.notification.dtos;

import java.io.Serializable;

public class OrderPlacedEvent implements Serializable {

    private Long orderId;
    private String customerName;
    private String customerEmail;
    private Double totalPrice;

    public OrderPlacedEvent() {}

    public OrderPlacedEvent(Long orderId, String customerName, String customerEmail, Double totalPrice) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.totalPrice = totalPrice;
    }

    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }

    public Double getTotalPrice() { return totalPrice; }
    public void setTotalPrice(Double totalPrice) { this.totalPrice = totalPrice; }

}
