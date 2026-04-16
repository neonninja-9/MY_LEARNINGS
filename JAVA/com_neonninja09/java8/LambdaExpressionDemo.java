package java8;

import java.util.Arrays;
import java.util.List;

public class LambdaExpressionDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8);

        numbers.forEach(number -> System.out.println(number * number));
    }
}
