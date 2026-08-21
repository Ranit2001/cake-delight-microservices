package com.cakedelight.order.dtos;

public class OrderItemDTO {

    private Long cakeId;
    private Integer quantity;
    private String cakeName;
    private Double unitPrice;
    private Double subtotal;

    public OrderItemDTO() {}

    public OrderItemDTO(Long cakeId, Integer quantity, String cakeName, Double unitPrice, Double subtotal) {
        this.cakeId = cakeId;
        this.quantity = quantity;
        this.cakeName = cakeName;
        this.unitPrice = unitPrice;
        this.subtotal = subtotal;
    }

    public Long getCakeId() { return cakeId; }
    public void setCakeId(Long cakeId) { this.cakeId = cakeId; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public String getCakeName() { return cakeName; }
    public void setCakeName(String cakeName) { this.cakeName = cakeName; }

    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }

    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }
}
