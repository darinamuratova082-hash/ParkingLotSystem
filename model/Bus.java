package model;

public class Bus extends Vehicle {

    public Bus(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double getHourlyRate() {
        return 1000;
    }
}
