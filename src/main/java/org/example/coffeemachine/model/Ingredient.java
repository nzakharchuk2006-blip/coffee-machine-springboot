package org.example.coffeemachine.model;

import java.math.BigDecimal;

public class Ingredient {

    private Long id;
    private String name;
    private BigDecimal quantity;
    private String unit;

    public Ingredient() {
    }

    public Ingredient(Long id, String name, BigDecimal quantity, String unit) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public String getUnit() {
        return unit;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}