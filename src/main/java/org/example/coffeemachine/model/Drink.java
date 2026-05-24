package org.example.coffeemachine.model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public class Drink {

    private Long id;
    private Long machineId;

    @NotBlank(message = "Назва напою не може бути порожньою")
    private String name;

    @DecimalMin(value = "0.0", message = "Ціна не може бути від’ємною")
    private BigDecimal price;

    @Min(value = 0, message = "Кількість порцій не може бути від’ємною")
    private int portions;

    private String description;

    public Drink() {
    }

    public Drink(Long id, Long machineId, String name, BigDecimal price, int portions, String description) {
        this.id = id;
        this.machineId = machineId;
        this.name = name;
        this.price = price;
        this.portions = portions;
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public Long getMachineId() {
        return machineId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getPortions() {
        return portions;
    }

    public String getDescription() {
        return description;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMachineId(Long machineId) {
        this.machineId = machineId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setPortions(int portions) {
        this.portions = portions;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}