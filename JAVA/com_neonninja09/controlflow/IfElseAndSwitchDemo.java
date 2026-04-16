package controlflow;

public class IfElseAndSwitchDemo {
    public static void main(String[] args) {
        int marks = 82;
        String day = "SAT";

        if (marks >= 90) {
            System.out.println("Grade: A+");
        } else if (marks >= 75) {
            System.out.println("Grade: A");
        } else if (marks >= 60) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        switch (day) {
            case "MON":
                System.out.println("Start of the work week");
                break;
            case "SAT":
            case "SUN":
                System.out.println("Weekend");
                break;
            default:
                System.out.println("Regular weekday");
        }
    }
}
