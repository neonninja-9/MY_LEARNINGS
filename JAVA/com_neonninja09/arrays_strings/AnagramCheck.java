package arrays_strings;

import java.util.Arrays;

public class AnagramCheck {
    public static boolean areAnagrams(String first, String second) {
        char[] firstChars = first.toLowerCase().replace(" ", "").toCharArray();
        char[] secondChars = second.toLowerCase().replace(" ", "").toCharArray();

        Arrays.sort(firstChars);
        Arrays.sort(secondChars);

        return Arrays.equals(firstChars, secondChars);
    }

    public static void main(String[] args) {
        String first = "listen";
        String second = "silent";
        System.out.println("Are anagrams: " + areAnagrams(first, second));
    }
}
