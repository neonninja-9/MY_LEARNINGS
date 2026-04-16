package collections;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class HashSetDemo {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 2, 3, 4, 4, 5};
        Set<Integer> uniqueNumbers = new HashSet<Integer>();

        for (int number : numbers) {
            uniqueNumbers.add(number);
        }

        System.out.println("Source: " + Arrays.toString(numbers));
        System.out.println("Unique values: " + uniqueNumbers);
    }
}
