package model;

import java.time.LocalDateTime;

public interface PricingStrategy {

    double calculatePrice(Vehicle vehicle, LocalDateTime exitTime);
}
