package oop;

public class Diamond_problem {

    interface InterfaceA {
        default void greet() {
            System.out.println("Hello from A");
        }
    }

    interface InterfaceB {
        default void greet() {
            System.out.println("Hello from B");
        }
    }

    // This class won't compile unless you override greet()
    class MyClass implements InterfaceA, InterfaceB {

        @Override
        public void greet() {
            // Tie-breaker: Explicitly choose InterfaceA's version
            InterfaceA.super.greet();

            // Or you can completely ignore both and do your own thing:
            // System.out.println("Hello from my custom class");
        }
    }
}