package arrays_strings;

import java.util.Arrays;

public class ArrayTraversalAndSum {
    public static void main(String[] args) {
        int[] numbers = {4, 7, 1, 9, 2};
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Sum: " + sum);
    }
}
