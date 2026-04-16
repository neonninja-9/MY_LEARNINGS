package arrays_strings;

public class StringMethodsDemo {
    public static void main(String[] args) {
        String text = "java interview prep";

        System.out.println("Original: " + text);
        System.out.println("Length: " + text.length());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Substring: " + text.substring(5, 14));
        System.out.println("Contains 'prep': " + text.contains("prep"));
    }
}
