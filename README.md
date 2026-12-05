# Hotel Management System
A beginner-friendly console application built with core Java and OOP.

## Run
Install JDK 17 or later. Open this folder in VS Code, then open Terminal > New Terminal.

```sh
javac *.java
java Main
```

## Features
- View all and available rooms
- Book rooms with customer details and stay duration
- Prevent duplicate bookings and validate input
- View active bookings, check out and generate bills

## OOP concepts
- Encapsulation: private fields and public accessors
- Abstraction: abstract Room class
- Inheritance: StandardRoom and DeluxeRoom extend Room
- Polymorphism: overridden calculateBill and getRoomType methods
- Association: Booking links a Customer and a Room

## Limitations
Five sample rooms with fixed nightly prices (Rs. 1000 and Rs. 2000). Data is stored in ArrayLists and resets on exit. No database, date-based reservations, or payment processing.
