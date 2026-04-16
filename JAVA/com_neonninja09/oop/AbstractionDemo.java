package oop;

public class AbstractionDemo {
    private abstract static class Shape {
        public abstract double area();
    }

    private static class Circle extends Shape {
        private double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    public static void main(String[] args) {
        Shape shape = new Circle(5);
        System.out.println("Circle area: " + shape.area());
    }
}
