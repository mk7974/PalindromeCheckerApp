public class PalindromeCheckerApp
{
    static void main() {
        System.out.println("Welcome to the Palindrome Checker Management System");
        System.out.println("Version 1.0");
        System.out.println("System initated successfully");

        String text = "madam";

        boolean isPalindrome = true;
        int left = 0;
        int right = text.length()-1;

        while(left<right)
        {
            if(text.charAt(left) != text.charAt(right)) {
                isPalindrome = false;
                break;
            }
                left++;
                right--;
        }
        if(isPalindrome)
            System.out.println("\"" + text + "\" is a palindrome.");
        else
            System.out.println("\"" + text + "\" is not a palindrome.");
        }
    }


