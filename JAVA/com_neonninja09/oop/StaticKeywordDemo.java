package oop;

public class StaticKeywordDemo {
    private static class Employee {
        private static int employeeCount = 0;
        private String name;

        Employee(String name) {
            this.name = name;
            employeeCount++;
        }
    }

    public static void main(String[] args) {
        Employee first = new Employee("Aditi");
        Employee second = new Employee("Rohan");

        System.out.println("Created employees: " + Employee.employeeCount);
        System.out.println("First employee name: " + first.name);
        System.out.println("Second employee name: " + second.name);
        System.out.println("Accessing employee count through class: " + Employee.employeeCount);
    }
}
