package model;

public class ElectricCar extends Car {

    public ElectricCar(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public double getHourlyRate() {
        return 400;
    }
}
