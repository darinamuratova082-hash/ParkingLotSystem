package model;

public class Bike extends Vehicle {

    public Bike(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double getHourlyRate() {
        return 200;
    }
}
