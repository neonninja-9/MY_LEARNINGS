package controlflow;

public class LoopsDemo {
    public static void main(String[] args) {
        int sum = 0;

        for (int i = 1; i <= 5; i++) {
            sum += i;
        }
        System.out.println("For loop sum: " + sum);

        int counter = 3;
        while (counter > 0) {
            System.out.println("While loop counter: " + counter);
            counter--;
        }

        int number = 1;
        do {
            System.out.println("Do-while value: " + number);
            number++;
        } while (number <= 2);
    }
}
