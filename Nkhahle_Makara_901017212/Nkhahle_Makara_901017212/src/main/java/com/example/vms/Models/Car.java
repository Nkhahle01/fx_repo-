package com.example.vms.Models;

public class Car extends Vehicle {
    private int numDoors;

    public Car(String brand, String model, int year, int numDoors) {
        super(brand, model, year);
        this.numDoors = numDoors;
    }

    @Override
    public String displayInfo() {
        return String.format("Type: Car\nBrand: %s\nModel: %s\nYear: %d\nDoors: %d\nAge: %d\n",
                brand, model, year, numDoors, calculateAge());
    }

    public int getNumDoors() { return numDoors; }
}
