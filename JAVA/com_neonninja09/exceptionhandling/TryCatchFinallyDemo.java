package exceptionhandling;

public class TryCatchFinallyDemo {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        try {
            int result = 10 / 0;
            System.out.println(result);
            System.out.println(numbers[5]);
        } catch (ArithmeticException exception) {
            System.out.println("Cannot divide by zero");
        } catch (ArrayIndexOutOfBoundsException exception) {
            System.out.println("Invalid array index");
        } finally {
            System.out.println("Finally block always runs");
        }
    }
}
