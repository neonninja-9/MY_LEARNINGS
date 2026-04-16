package basics;

public class TypeCastingDemo {
    public static void main(String[] args) {
        int wholeNumber = 25;
        double widenedValue = wholeNumber;

        double decimalNumber = 19.99;
        int narrowedValue = (int) decimalNumber;

        System.out.println("Widening int to double: " + widenedValue);
        System.out.println("Narrowing double to int: " + narrowedValue);
    }
}
