package com.example.vms.Models;

import java.time.Year;


public class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public String displayInfo() {
        return String.format("Type: Generic Vehicle\nBrand: %s\nModel: %s\nYear: %d\nAge: %d\n",
                brand, model, year, calculateAge());
    }

    public int calculateAge() {
        int currentYear = Year.now().getValue();
        return currentYear - year;
    }

    // getters (optional, used for further extension)
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }
}