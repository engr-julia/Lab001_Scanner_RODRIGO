import java.util.*;

public class Lab001_RODRIGO {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a word/phrase: ");
        String userInput = s.nextLine();

        if (isPalindrome(userInput)) {
            System.out.println(userInput + " is a palindrome.");
        }
        else {System.out.println(userInput + " is NOT a palindrome.");
        }

        s.close();

    }

    public static boolean isPalindrome(String input) {

        String cleanInput = input.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");

        if (cleanInput.isEmpty()) {
            return false;
        }

        int left = 0;
        int right = cleanInput.length() - 1;

        while (left < right) {
            if (cleanInput.charAt(left) != cleanInput.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;

    }

}

