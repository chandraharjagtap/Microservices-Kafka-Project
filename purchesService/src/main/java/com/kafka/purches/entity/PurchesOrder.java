package com.kafka.purches.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PurchesOrder")
public class PurchesOrder {

    @Id
    private String purchesId;
    private String orderId;
    private int quantity;
    private double price;

    @Transient
    private List<Order> orders=new ArrayList<>();

    public String getPurchesId() {
        return purchesId;
    }

    public void setPurchesId(String purchesId) {
        this.purchesId = purchesId;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;

    }

    public PurchesOrder(String purchesId, String orderId, int quantity, double price, List<Order> orders) {
        this.purchesId = purchesId;
        this.orderId = orderId;
        this.quantity = quantity;
        this.price = price;
        this.orders = orders;
    }

    public PurchesOrder() {
    }
}
