# Vehicle Management System

## A. Project Overview

This project is a simple Java program that manages different types of vehicles and their drivers.
It shows how to use three important OOP ideas:

- **Inheritance** - `Car`, `Motorcycle` and `Truck` inherit from the class `Vehicle`.
- **Abstraction** - `Vehicle` is an abstract class. It has abstract methods that every subclass must write in its own way.
- **Composition and aggregation** - every vehicle has a `Driver`, and one driver can drive many vehicles.

The program creates three vehicles and two drivers, stores the vehicles in one array
and uses a loop to start the engine, show the information and stop the engine of each vehicle.

## B. Class Hierarchy

![UML diagram](docs/uml_diagram.png)

### Vehicle (abstract superclass)

Fields: `brand` (private), `year` (protected), `driver` (private).

- The constructor takes `brand` and `year`.
- `startEngine()` and `stopEngine()` are **abstract** methods. They have no body here.
- `displayInfo()` is a **concrete** method. It prints the brand and the year.
- `setDriver()`, `getDriver()` and `showDriver()` work with the driver.
  `showDriver()` checks for `null`, so the program does not crash if a vehicle has no driver.

### Subclasses

| Class | Extra fields |
|---|---|
| `Car` | `doors` (int), `fuelType` (String) |
| `Motorcycle` | `hasSidecar` (boolean) |
| `Truck` | `capacity` (double), `numAxles` (int) |

Each subclass uses `extends Vehicle` and calls `super(brand, year)` in its constructor.
This is **constructor chaining**: the subclass constructor first runs the `Vehicle` constructor.

### Overridden methods

Every subclass overrides (`@Override`):

- `startEngine()` - each vehicle prints its own message, for example "Car engine starts: vroom!".
- `stopEngine()` - each vehicle prints its own stop message.
- `displayInfo()` - calls `super.displayInfo()` and then prints the extra fields of the subclass.

### Driver

Fields: `name`, `licenseNumber`. Method: `displayDriverInfo()`.

A vehicle **has a** driver. In the program one driver (Daniyar) drives two vehicles,
so one driver can be connected to many vehicles (aggregation).

### Access modifiers

- `private` - most fields. Only the class itself can use them.
- `protected` - `year` in `Vehicle`. The subclasses can use it directly.
- `public` - constructors and methods, so `Main` can use them.

## C. How to Compile and Run

```
cd src
javac *.java
java Main
```

## D. Screenshots

Program output:

![Program output](docs/screenshots/output.png)

## E. Reflection
Inheritance made the design much simpler. All vehicles have a brand and a year,
so I wrote these fields only once in the Vehicle class, and Car, Motorcycle and
Truck got them automatically with extends. Each subclass only adds its own fields,
like doors or capacity. Method overriding helped me give every vehicle its own
behavior: the same method startEngine() prints a different message for a car,
a motorcycle and a truck. Because Vehicle is abstract, I can keep all vehicles in
one array and call the same methods in one loop.

The most difficult part for me was understanding access modifiers. At first I
was not sure when to use private and when to use protected. I made year protected,
so the subclasses can use it directly, but brand private, so it can be read only
through getBrand(). I also learned that a field with no modifier (default) can be
used by any class in the same package, which is less safe. Another new thing was
working with Git branches. I created a separate branch for each part of the
project and then merged them into main.
