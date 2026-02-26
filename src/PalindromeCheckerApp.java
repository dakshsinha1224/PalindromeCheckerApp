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
            twoPointerCheck("madam");
        }

        public static void twoPointerCheck(String word) {
            char[] arr = word.toCharArray();
            int left = 0, right = arr.length - 1;
            boolean isPalindrome = true;
            while (left < right) {
                if (arr[left] != arr[right]) {
                    isPalindrome = false;
                    break;
                }
                left++;
                right--;
            }
            if (isPalindrome)
                System.out.println("Two Pointer → Palindrome");
            else
                System.out.println("Not Palindrome");
        }
    }
}