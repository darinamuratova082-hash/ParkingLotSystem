package model;

import java.time.LocalDateTime;
import java.time.Duration;

public abstract class Vehicle implements Identifiable, Billable {

    private String plateNumber;
    private LocalDateTime entryTime;

    public Vehicle(String plateNumber) {
        this.plateNumber = plateNumber;
        this.entryTime = LocalDateTime.now();
    }

    @Override
    public String getId() {
        return plateNumber;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public abstract double getHourlyRate();

    @Override
    public double calculateFee(LocalDateTime exitTime) {

        long minutes = Duration.between(entryTime, exitTime).toMinutes();

        long hours = Math.max(1, (minutes + 59) / 60);

        return hours * getHourlyRate();
    }
}
