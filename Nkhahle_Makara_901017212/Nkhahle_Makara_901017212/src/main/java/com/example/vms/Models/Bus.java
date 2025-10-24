package com.example.vms.Models;

/** Bus subclass */
public class Bus extends Vehicle {
    private int passengerCapacity;

    public Bus(String brand, String model, int year, int passengerCapacity) {
        super(brand, model, year);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public String displayInfo() {
        return String.format("Type: Bus\nBrand: %s\nModel: %s\nYear: %d\nPassenger Capacity: %d\nAge: %d\n",
                brand, model, year, passengerCapacity, calculateAge());
    }

    public int getPassengerCapacity() { return passengerCapacity; }
}
