package org.example.coffeemachine.model;

import java.math.BigDecimal;

public class Account {

    private Long id;
    private Long userId;
    private String cardNumber;
    private BigDecimal balance;
    private boolean blocked;

    public Account() {
    }

    public Account(Long id, Long userId, String cardNumber, BigDecimal balance, boolean blocked) {
        this.id = id;
        this.userId = userId;
        this.cardNumber = cardNumber;
        this.balance = balance;
        this.blocked = blocked;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }
}