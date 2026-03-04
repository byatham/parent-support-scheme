package com.telangana.scheme.core;

import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle {
    private String model;

    public Vehicle(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }
}

class ElectricCar extends Vehicle {
    private int kilowattHours;

    public ElectricCar(String model, int kilowattHours) {
        super(model);
        this.kilowattHours = kilowattHours;
    }

    public int getKilowattHours() {
        return kilowattHours;
    }
}

class Car extends Vehicle {
    public Car(String model) {
        super(model);
    }
}

class Garage {
    private List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }
}


