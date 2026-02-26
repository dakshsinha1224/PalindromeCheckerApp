import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class PalindromeCheckerApp {

    public static void main(String[] args) {
        displayWelcomeMessage();
    }

    public static void displayWelcomeMessage() {
        System.out.println("===================================");
        System.out.println("Palindrome Checker App");
        System.out.println("Version: 1.0");
        System.out.println("===================================");
    }
    public class PalindromeCheckerApp {

        public static void main(String[] args) {
            hardcodedPalindrome();
        }

        public static void hardcodedPalindrome() {
            String word = "madam";

            if (word.equals("madam"))
                System.out.println("Hardcoded check → It is a Palindrome");
            else
                System.out.println("Not a Palindrome");
        }
    }
    public class PalindromeCheckerApp {

        public static void main(String[] args) {
            queueVsStack("madam");
        }

        public static void queueVsStack(String word) {
            Queue<Character> queue = new LinkedList<>();
            Stack<Character> stack = new Stack<>();
            for (char ch : word.toCharArray()) {
                queue.add(ch);
                stack.push(ch);
            }
            boolean isPalindrome = true;
            while (!queue.isEmpty()) {
                if (!queue.remove().equals(stack.pop())) {
                    isPalindrome = false;
                    break;
                }
            }
            if (isPalindrome)
                System.out.println("Queue vs Stack → Palindrome");
            else
                System.out.println("Not Palindrome");
        }
    }
}