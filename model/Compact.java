package model;

public class Compact extends ParkingSpot {

    public Compact(int spotNumber) {
        super(spotNumber);
    }

    @Override
    public boolean canFit(Vehicle vehicle) {
        return vehicle instanceof Bike || vehicle instanceof Car;
    }
}
