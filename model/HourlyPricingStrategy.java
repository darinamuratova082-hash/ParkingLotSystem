package model;

import java.time.LocalDateTime;

public class HourlyPricingStrategy implements PricingStrategy {

    @Override
    public double calculatePrice(Vehicle vehicle, LocalDateTime exitTime) {
        return vehicle.calculateFee(exitTime);
    }
}