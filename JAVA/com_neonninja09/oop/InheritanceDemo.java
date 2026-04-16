package oop;

public class InheritanceDemo {
    private static class Vehicle {
        public void start() {
            System.out.println("Vehicle is starting");
        }
    }

    private static class Car extends Vehicle {
        public void drive() {
            System.out.println("Car is driving");
        }
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.start();
        car.drive();
    }
}
