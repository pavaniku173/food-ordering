package com.info.food_ordering.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Entity
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)

public class FoodOrder {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private LocalDateTime orderDate;
    private String deliveryAddress;
    private double totalPrice;

    @ElementCollection
    private List<OrderItem> items;

    public FoodOrder() {
    }

    public FoodOrder(Long id, String customerName, LocalDateTime orderDate, String deliveryAddress, double totalPrice, List<OrderItem> items) {
        this.id = id;
        this.customerName = customerName;
        this.orderDate = orderDate;
        this.deliveryAddress = deliveryAddress;
        this.totalPrice = totalPrice;
        this.items = items;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        FoodOrder foodOrder = (FoodOrder) o;
        return Double.compare(totalPrice, foodOrder.totalPrice) == 0 && Objects.equals(id, foodOrder.id) && Objects.equals(customerName, foodOrder.customerName) && Objects.equals(orderDate, foodOrder.orderDate) && Objects.equals(deliveryAddress, foodOrder.deliveryAddress) && Objects.equals(items, foodOrder.items);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, customerName, orderDate, deliveryAddress, totalPrice, items);
    }


    @PrePersist
    protected void createDate(){
        if(this.orderDate == null){
            this.orderDate = LocalDateTime.now();
        }
    }
    @Override
    public String toString() {
        return "FoodOrder{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", orderDate=" + orderDate +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", totalPrice=" + totalPrice +
                ", items=" + items +
                '}';
    }
}
