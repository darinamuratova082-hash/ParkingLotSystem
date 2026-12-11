package service;
import exception.ParkingFullException;
import exception.InvalidVehicleException;

import model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;
import java.time.LocalDateTime;
import repository.FileRepository;

public class ParkingService {

    private List<ParkingSpot> parkingSpots;
    private List<Ticket> tickets;
    private Set<Integer> occupiedSpotNumbers;
    private Map<String, Ticket> activeTickets;
    private FileRepository fileRepository;
    private PricingStrategy pricingStrategy;

    public ParkingService() {
        parkingSpots = new ArrayList<>();
        tickets = new ArrayList<>();
        occupiedSpotNumbers = new HashSet<>();
        activeTickets = new HashMap<>();
        fileRepository = new FileRepository();
        pricingStrategy = new HourlyPricingStrategy();
    }

    public void addParkingSpot(ParkingSpot spot) {
        parkingSpots.add(spot);
    }

    public Ticket parkVehicle(Vehicle vehicle)
            throws ParkingFullException, InvalidVehicleException {
        if (vehicle == null
                || vehicle.getPlateNumber() == null
                || vehicle.getPlateNumber().isBlank()) {

            throw new InvalidVehicleException("Invalid vehicle number!");
        }

        if (activeTickets.containsKey(vehicle.getPlateNumber())) {
            throw new InvalidVehicleException("This vehicle is already parked!");
        }

        for (ParkingSpot spot : parkingSpots) {

            if (spot.isAvailable() && spot.canFit(vehicle)) {

                spot.parkVehicle(vehicle);
                occupiedSpotNumbers.add(spot.getSpotNumber());

                Ticket ticket = new Ticket(
                        "T" + (tickets.size() + 1),
                        vehicle,
                        spot
                );

                tickets.add(ticket);
                activeTickets.put(vehicle.getPlateNumber(), ticket);
                fileRepository.save(
                        "Ticket: " + ticket.getTicketId()
                                + ", Vehicle: " + vehicle.getPlateNumber()
                                + ", Spot: " + spot.getSpotNumber()
                                + ", Entry: " + ticket.getEntryTime()
                                + System.lineSeparator()
                );

                return ticket;
            }
        }

        throw new ParkingFullException("Parking lot is full!");
    }

    public double removeVehicle(String plateNumber) {

        Ticket ticket = activeTickets.get(plateNumber);

        if (ticket == null) {
            return -1;
        }

        ParkingSpot spot = ticket.getParkingSpot();
        Vehicle vehicle = spot.removeVehicle();

        occupiedSpotNumbers.remove(spot.getSpotNumber());
        activeTickets.remove(plateNumber);

        double fee = pricingStrategy.calculatePrice(vehicle, LocalDateTime.now());

        fileRepository.save(
                "Exit: Vehicle: " + plateNumber
                        + ", Fee: " + fee + " KZT"
                        + System.lineSeparator()
        );

        return fee;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public Set<Integer> getOccupiedSpotNumbers() {
        return new HashSet<>(occupiedSpotNumbers);
    }

    public Map<String, Ticket> getActiveTickets() {
        return new HashMap<>(activeTickets);
    }
    public long countOccupiedSpots() {
        return parkingSpots.stream()
                .filter(spot -> !spot.isAvailable())
                .count();
    }

    public List<Vehicle> getAllVehicles() {
        return parkingSpots.stream()
                .filter(spot -> !spot.isAvailable())
                .map(ParkingSpot::getParkedVehicle)
                .toList();
    }

    public List<ParkingSpot> getAvailableSpots() {
        return parkingSpots.stream()
                .filter(ParkingSpot::isAvailable)
                .toList();
    }
}
