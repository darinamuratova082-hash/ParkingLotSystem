package app;

import model.*;
import service.ParkingService;
import exception.ParkingFullException;
import exception.InvalidVehicleException;

public class Main {

    public static void main(String[] args) {

        ParkingService parking = new ParkingService();

        // Create parking spots
        parking.addParkingSpot(new Compact(1));
        parking.addParkingSpot(new Compact(2));
        parking.addParkingSpot(new Large(3));

        // Create vehicles
        Vehicle car = new Car("123ABC");
        Vehicle bike = new Bike("456DEF");
        Vehicle bus = new Bus("789GHI");

        // Park vehicles
        System.out.println("=== PARKING LOT SYSTEM ===");

        try {
            System.out.println("Car:");
            parking.parkVehicle(car);

            System.out.println("Bike:");
            parking.parkVehicle(bike);

            System.out.println("Bus:");
            parking.parkVehicle(bus);

        } catch (ParkingFullException | InvalidVehicleException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\n=== PARKING STATUS ===");

        for (ParkingSpot spot : parking.getParkingSpots()) {

            if (spot.isAvailable()) {
                System.out.println("Spot " + spot.getSpotNumber() + " is free");
            } else {
                System.out.println(
                        "Spot " + spot.getSpotNumber()
                                + " is occupied by "
                                + spot.getParkedVehicle().getPlateNumber()
                );
            }
        }

        // Remove a vehicle
        System.out.println("\n=== VEHICLE EXIT ===");

        double fee = parking.removeVehicle("123ABC");

        System.out.println("Parking fee: " + fee + " KZT");
    }
}