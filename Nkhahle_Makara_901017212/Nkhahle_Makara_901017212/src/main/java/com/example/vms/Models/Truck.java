package com.example.vms.Models;

public class Truck extends Vehicle {
    private double loadCapacity; // tonnes or kg according to your choice

    public Truck(String brand, String model, int year, double loadCapacity) {
        super(brand, model, year);
        this.loadCapacity = loadCapacity;
    }

    @Override
    public String displayInfo() {
        return String.format("Type: Truck\nBrand: %s\nModel: %s\nYear: %d\nLoad Capacity: %.2f\nAge: %d\n",
                brand, model, year, loadCapacity, calculateAge());
    }

    public double getLoadCapacity() { return loadCapacity; }
}
