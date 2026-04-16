package basics;

import java.util.Scanner;

public class InputOutputDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your years of experience: ");
        int experience = scanner.nextInt();

        System.out.println("Candidate " + name + " has " + experience + " years of experience.");
        scanner.close();
    }
}
