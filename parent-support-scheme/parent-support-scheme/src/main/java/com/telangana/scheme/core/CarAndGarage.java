package com.telangana.scheme.core;

public class CarAndGarage {
    public static void main(String[] args) {

        Garage garage = new Garage();

        garage.addVehicle(new Car("Honda"));
        garage.addVehicle(new ElectricCar("Tesla", 75));
        garage.addVehicle(new ElectricCar("BYD", 60));
        garage.addVehicle(new Car("Hyundai"));

        // Total vehicles
        long totalVehicles = garage.getVehicles().size();

        // Electric cars count
        long electricCars = garage.getVehicles().stream()
                .filter(v -> v instanceof ElectricCar)
                .count();

        System.out.println("Total vehicles: " + totalVehicles);
        System.out.println("Electric cars: " + electricCars);
    }
}
