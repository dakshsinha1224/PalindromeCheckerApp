import java.util.Deque;
import java.util.LinkedList;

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
            dequePalindrome("madam");
        }

        public static void dequePalindrome(String word) {
            Deque<Character> deque = new LinkedList<>();
            for (char ch : word.toCharArray()) deque.add(ch);

            boolean isPalindrome = true;
            while (deque.size() > 1) {
                if (!deque.removeFirst().equals(deque.removeLast())) {
                    isPalindrome = false;
                    break;
                }
            }
            if (isPalindrome)
                System.out.println("Deque → Palindrome");
            else
                System.out.println("Not Palindrome");
        }
    }
}