package arrays_strings;

public class PalindromeCheck {
    public static boolean isPalindrome(String input) {
        String normalized = input.toLowerCase().replace(" ", "");
        int left = 0;
        int right = normalized.length() - 1;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        String text = "Naman";
        System.out.println(text + " is palindrome: " + isPalindrome(text));
    }
}
