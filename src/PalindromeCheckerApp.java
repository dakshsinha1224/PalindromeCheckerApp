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
            stackPalindrome("madam");
        }

        public static void stackPalindrome(String word) {
            Stack<Character> stack = new Stack<>();
            for (char ch : word.toCharArray()) stack.push(ch);

            String reversed = "";
            while (!stack.isEmpty()) reversed += stack.pop();

            if (word.equals(reversed))
                System.out.println("Stack → Palindrome");
            else
                System.out.println("Not Palindrome");
        }
    }
}