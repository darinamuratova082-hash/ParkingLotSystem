package model;

public class Car extends Vehicle {

    public Car(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double getHourlyRate() {
        return 500;
    }
}
