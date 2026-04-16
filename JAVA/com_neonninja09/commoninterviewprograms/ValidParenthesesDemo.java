package commoninterviewprograms;

import java.util.ArrayDeque;
import java.util.Deque;

public class ValidParenthesesDemo {
    public static boolean isValid(String input) {
        Deque<Character> stack = new ArrayDeque<Character>();

        for (char current : input.toCharArray()) {
            if (current == '(' || current == '[' || current == '{') {
                stack.push(current);
            } else {
                if (stack.isEmpty()) {
                    return false;
                }

                char open = stack.pop();
                if ((current == ')' && open != '(')
                        || (current == ']' && open != '[')
                        || (current == '}' && open != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String input = "{[()]}";
        System.out.println(input + " is valid: " + isValid(input));
    }
}
