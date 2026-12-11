# Parking Lot System (B5)

A Java console application that manages parking spots, vehicle entry and exit,
parking tickets, and hourly parking fees.

## Requirements
- Java 17 or newer
- IntelliJ IDEA or another Java IDE

## How to run
1. Open the `ParkingotSystem` folder in your IDE.
2. Mark `src` as the Sources Root if your IDE does not detect it automatically.
3. Run `app.Main`.

You can also compile and run from a terminal in the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out app.Main
```

## Main functionality
- Creates compact and large parking spots.
- Parks cars, bikes, and buses in compatible available spots.
- Creates a ticket for every parked vehicle.
- Prevents a vehicle with the same plate number from being parked twice at once.
- Removes a vehicle and calculates its parking fee (minimum one billable hour).
- Saves entry and exit records in `parking_data.txt`.

## Vehicle hourly rates
| Vehicle | Rate |
|---|---:|
| Bike | 200 KZT/hour |
| Car | 500 KZT/hour |
| Electric car | 400 KZT/hour |
| Bus | 1000 KZT/hour |

## Project structure
- `app` — application entry point.
- `model` — vehicles, parking spots, tickets, interfaces, and pricing strategy.
- `service` — parking business logic.
- `repository` — file storage and generic repository.
- `exception` — custom exceptions.

## OOP and required Java concepts
- **Encapsulation:** model fields are private and accessed through methods.
- **Inheritance:** `Car`, `Bike`, and `Bus` extend `Vehicle`; `ElectricCar` extends `Car`.
- **Polymorphism:** vehicle subclasses override `getHourlyRate()`; parking spot subclasses implement `canFit()`.
- **Abstraction:** `Vehicle` and `ParkingSpot` are abstract classes.
- **Interfaces:** `Identifiable`, `Billable`, and `PricingStrategy`.
- **Custom exceptions:** `ParkingFullException` and `InvalidVehicleException`.
- **Collections:** `List` stores spots and ticket history; `Set` tracks occupied spot numbers; `Map` stores active tickets by plate number.
- **Generics:** `GenericRepository<T>`.
- **File I/O:** entry and exit information is appended to `parking_data.txt`.
- **Stream API:** `filter()`, `map()`, `count()`, and `toList()` are used to query parking data.
- **Design pattern:** Strategy pattern through `PricingStrategy` and `HourlyPricingStrategy`.

## UML
See `UML.puml` for the class diagram source. It can be rendered with PlantUML.
