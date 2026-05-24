package org.example.coffeemachine.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Purchase {

    private Long id;
    private Long userId;
    private Long drinkId;
    private int quantity;
    private BigDecimal totalPrice;
    private LocalDateTime createdAt;

    public Purchase() {
    }

    public Purchase(Long id, Long userId, Long drinkId, int quantity,
                    BigDecimal totalPrice, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.drinkId = drinkId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getDrinkId() {
        return drinkId;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setDrinkId(Long drinkId) {
        this.drinkId = drinkId;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}