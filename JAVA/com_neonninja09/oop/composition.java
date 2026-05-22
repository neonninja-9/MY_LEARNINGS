package oop;

public class composition {
    static class Engine {
        public Engine() {

        }
    }

    static class Car {
        Engine engine; // Car has an engine

        public Car() {
            this.engine = new Engine();
        }

    }

    public static void main(String[] args) {
        Car c1 = new Car();

        // Engine object is created INSIDE car.
        // So Car HAS an engine.

        // If Car is deleted,
        // Engine is also deleted.

        // Strong ownership → Composition
    }

}
