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
            reverseUsingLoop("madam");
        }

        public static void reverseUsingLoop(String word) {
            String reversed = "";
            for (int i = word.length() - 1; i >= 0; i--) {
                reversed += word.charAt(i);
            }
            if (word.equals(reversed))
                System.out.println("Reverse Loop → Palindrome");
            else
                System.out.println("Not Palindrome");
        }
    }
}