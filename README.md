# Vehicle Management System

## 1. Project Overview

This project is a simple Vehicle Management System written in Java. The main idea is to create different types of vehicles and assign drivers to them.

In this project, I created three types of vehicles: **Car, Motorcycle, and Truck**. They all have some common information, such as brand and year, but each type also has its own additional fields.

While working on this assignment, I used several OOP concepts:

- **Inheritance** – Car, Motorcycle, and Truck inherit common fields and methods from the Vehicle class.
- **Abstraction** – Vehicle is an abstract class, so it cannot be used to create an object directly.
- **Polymorphism** – I put different vehicle objects into one Vehicle array and used a loop to work with them.
- **Encapsulation** – I used private and protected fields to control access to information.
- **Association** – Drivers can be assigned to vehicles. One driver can also be assigned to more than one vehicle.

## 2. Class Hierarchy

### Vehicle.java

Vehicle is the main abstract class. It contains the information and methods that are common for all vehicles.

It has three fields:

- `brand` – vehicle brand.
- `year` – year of production.
- `driver` – assigned driver.

It also contains the following methods:

- `startEngine()` – abstract method.
- `stopEngine()` – abstract method.
- `displayInfo()` – displays the brand and year.
- `assignDriver()` – assigns a driver to a vehicle.
- `displayDriverInfo()` – displays information about the assigned driver.

### Car.java

Car inherits from Vehicle. It has two additional fields: `doors` and `fuelType`.

It also overrides the `startEngine()` and `stopEngine()` methods to display messages related to a car.

### Motorcycle.java

Motorcycle also inherits from Vehicle. Its additional field is `hasSidecar`, which shows whether the motorcycle has a sidecar or not.

It overrides the same two engine methods.

### Truck.java

Truck inherits from Vehicle and has two additional fields: `capacity` and `numAxles`.

Like the other subclasses, it overrides the engine methods with truck-specific messages.

### Driver.java

The Driver class stores information about a driver:

- `name`
- `licenseNumber`

It has a `displayDriverInfo()` method that prints this information.

### Main.java

This class contains the main method, where I created all the objects and tested the program.

First, I created one car, one motorcycle, and one truck. Then I created two drivers and assigned them to the vehicles.

After that, I stored all three vehicles in a Vehicle array and used a for-each loop to go through them. For each vehicle, the program starts the engine, displays its information, stops the engine, and shows the driver's information.

### Access Modifiers

I used different access modifiers in the project:

- `private` – for fields that should only be accessed inside their own class.
- `protected` – for brand and year in Vehicle, so subclasses can access them.
- `public` – for constructors and methods that are used by other classes.

I did not use the default access modifier in this project.

## 3. How to Compile and Run

To run this project, Java JDK must be installed.

First, open the terminal in the project folder and compile the files:

```bash
javac -d out .\src\*.java
```

Then run the program:

```bash
java -cp out Main
```

The program will display information about all vehicles and their assigned drivers.

## 4. Screenshots

![Program output](docs/screenshots/program-output.png)

The output shows that:

- All three vehicle objects were created.
- Engine start and stop methods work for each vehicle.
- Vehicle brand and year are displayed.
- Driver information is displayed correctly.
- The program processes all vehicles using one array and a loop.

## 5. Reflection

While doing this assignment, I understood better how inheritance works in Java. It was useful because I did not have to write the same fields and methods separately in every vehicle class. I could put the common information in the Vehicle class and then use it in Car, Motorcycle, and Truck.

I also learned how method overriding works. Each vehicle has the same method names, but they can display different messages depending on the object.

One thing I had some difficulties with. At first, I had problems running the program the button was gray, and it said "The file in the editor is not runnable".I spend a lot of time to solve but couldn't so I used the terminal to compile and run it, which helped me to see that it runs without mistakes.
