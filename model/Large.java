package model;

public class Large extends ParkingSpot {

    public Large(int spotNumber) {
        super(spotNumber);
    }

    @Override
    public boolean canFit(Vehicle vehicle) {
        return vehicle != null;
    }
}
