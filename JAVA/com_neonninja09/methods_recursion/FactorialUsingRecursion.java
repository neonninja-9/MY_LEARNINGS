package methods_recursion;

public class FactorialUsingRecursion {
    public static long factorial(int number) {
        if (number <= 1) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public static void main(String[] args) {
        int number = 5;
        System.out.println("Factorial of " + number + ": " + factorial(number));
    }
}
