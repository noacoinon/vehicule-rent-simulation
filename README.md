# Bike Sharing System – COO Project (L3 S5)

## Authors
- Coinon Noa
- Intile Florentin

## Project Description
This project is a Java simulation of a bike sharing system inspired by real-world free-floating and station-based services.
The system manages stations, vehicles, a control center, maintenance operations, and random events such as breakdowns and thefts.

The goal of this project is to apply object-oriented design principles and design patterns seen in the COO course.

## Design Choices
- **Singleton**: The `ControlCenter` class is implemented as a singleton to ensure a unique supervision entity.
- **Strategy**: The redistribution algorithm is abstracted using the `DistributionStrategy` interface.
- **Decorator**: Bike accessories (basket, luggage rack) are implemented using the decorator pattern.
- **State**: Vehicle states (available, rented, broken, stolen) are modeled using the State pattern.
- **Observer**: The control center observes stations and mechanics to react to system events.

The architecture allows easy extension to new vehicle types (e.g., scooters) and new redistribution strategies.

## How To :

### Get the project
you can download the source code at this address : https://gitlab.univ-lille.fr/florentin.intile.etu/coo-projet-l3s5/-/tree/01c9c97c16e79ac1977248738be4fa2ba2642e23/

### Compilation and Execution
This project is designed to be compiled and executed **without any IDE**, using the command line. For using the command, you must be in the coo-projet-l3s5 folder.

#### Requirements
- Java **17** (or higher)
- GNU Make

#### Compile the project
```bash
make
```

#### Run tests
```bash
make test
```

#### Clean compiled files
```bash
make clean
```

#### Create the .jar file 
```bash
make jar
```

#### Run the programme
```bash
make run
```

### During the Execution

The programme will ask you some number to create the simulation :
the number of station wanted,
the number of vehicle wanted,
the number of user wanted,
and the number of round you want to play.

## UML Diagrams

### Class Diagram

![Vehicle uml](uml/Vehicle.jpeg)
![Other UML](uml/User_Station_ControlCenter_Mecanic.jpeg)

## Tests
Unit tests are written using **JUnit 5**.
The cover :
- Vehicle state transitions
- Station behavior
- Redistribution logic
- Maintenance operations
Tests can be executed using:
```bash
make test
```

## Limitations
- The simulation relies on random events, which may lead to different outcomes at each execution.
- The redistribution strategy implemented is a simple round-robin algorithm.

