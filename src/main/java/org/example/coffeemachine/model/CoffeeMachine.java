package org.example.coffeemachine.model;

public class CoffeeMachine {

    private Long id;
    private String location;
    private String serialNumber;

    public CoffeeMachine() {
    }

    public CoffeeMachine(Long id, String location, String serialNumber) {
        this.id = id;
        this.location = location;
        this.serialNumber = serialNumber;
    }

    public Long getId() {
        return id;
    }

    public String getLocation() {
        return location;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }
}