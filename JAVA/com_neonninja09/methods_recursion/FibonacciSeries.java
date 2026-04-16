package methods_recursion;

public class FibonacciSeries {
    public static int fibonacciRecursive(int number) {
        if (number <= 1) {
            return number;
        }
        return fibonacciRecursive(number - 1) + fibonacciRecursive(number - 2);
    }

    public static void main(String[] args) {
        int terms = 7;
        int first = 0;
        int second = 1;

        System.out.print("Iterative series: ");
        for (int i = 0; i < terms; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
        System.out.println();

        System.out.println("Recursive value at index 6: " + fibonacciRecursive(6));
    }
}
