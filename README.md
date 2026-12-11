Parking Lot System (B5)

A Java console application that simulates a parking lot management system. It allows users to park vehicles, remove them, manage parking spots, generate parking tickets, and calculate parking fees.

Requirements

* Java 17 or newer
* IntelliJ IDEA or another Java IDE

How to Run

1. Open the ParkingotSystem project in your IDE.
2. Make sure the src folder is marked as Sources Root.
3. Open src/app/Main.java.
4. Run the Main class.

You can also compile and run the project from the terminal:

javac -d out $(find src -name "*.java")
java -cp out app.Main

Main Features

The application provides an interactive console menu with the following options:

1. Park a Vehicle — choose a vehicle type and enter its plate number.
2. Remove a Vehicle — remove a parked vehicle and calculate its parking fee.
3. Show Parking Status — display available and occupied parking spots.
4. Show Active Vehicles — display all currently parked vehicles.
5. Exit — close the application.

Additional functionality:

* Creates compact and large parking spots.
* Supports cars, bikes, and buses.
* Assigns vehicles to compatible available parking spots.
* Generates a unique ticket ID for each parking session.
* Validates vehicle plate numbers.
* Handles parking capacity errors and invalid menu input.
* Saves vehicle entry information to parking_data.txt.
* Calculates parking fees using a pricing strategy.

Vehicle Hourly Rates

Vehicle	Hourly Rate
Bike	200 KZT
Car	500 KZT
Electric Car	400 KZT
Bus	1000 KZT

The rates are defined in the corresponding vehicle classes.

Project Structure

ParkingotSystem/
│
├── src/
│   ├── app/
│   │   └── Main.java
│   │
│   ├── model/
│   │   ├── Vehicle.java
│   │   ├── Car.java
│   │   ├── ElectricCar.java
│   │   ├── Bike.java
│   │   ├── Bus.java
│   │   ├── ParkingSpot.java
│   │   ├── Compact.java
│   │   ├── Large.java
│   │   ├── Ticket.java
│   │   ├── Identifiable.java
│   │   ├── Billable.java
│   │   └── PricingStrategy.java
│   │
│   ├── service/
│   │   └── ParkingService.java
│   │
│   ├── repository/
│   │   ├── FileRepository.java
│   │   └── GenericRepository.java
│   │
│   └── exception/
│       ├── ParkingFullException.java
│       └── InvalidVehicleException.java
│
├── README.md
├── UML.puml
└── .gitignore

Object-Oriented Programming Concepts

* Encapsulation: private fields and public methods control access to object data.
* Inheritance: Car, Bike, and Bus extend Vehicle; ElectricCar extends Car.
* Polymorphism: vehicle subclasses provide their own hourly rates, while parking spot subclasses implement vehicle compatibility.
* Abstraction: abstract classes Vehicle and ParkingSpot define common behavior.
* Interfaces: Identifiable, Billable, and PricingStrategy define common contracts.
* Custom Exceptions: ParkingFullException and InvalidVehicleException handle application errors.
* Collections: List stores parking spots and tickets.
* Generics: GenericRepository<T> demonstrates generic data storage.
* File I/O: vehicle entry information is saved to parking_data.txt.
* Stream API: filter(), map(), count(), and toList() are used to process parking data.
* Strategy Pattern: PricingStrategy and HourlyPricingStrategy separate parking fee calculation from the main service logic.

UML Diagram

The UML.puml file contains the project’s class diagram, including classes, interfaces, inheritance relationships, and dependencies.

It can be rendered using PlantUML.
