package com.example.model;

import java.util.UUID;

public class Address {

    private UUID id;
    private String city;
    private String street;
    private int house;
    private UUID userId;


    public Address(UUID id, String city, String street, int house, UUID userId) {
        this.id = id;
        this.city = city;
        this.street = street;
        this.house = house;
        this.userId = userId;
    }

    public Address() {}


    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public int getHouse() { return house; }
    public void setHouse(int house) { this.house = house; }

    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
}