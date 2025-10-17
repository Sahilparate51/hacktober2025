import java.util.Scanner;

public class PalindromeChecker {

    // Method to check if string is palindrome
    static boolean isPalindrome(String text) {
        String clean = text.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(clean).reverse().toString();
        return clean.equals(reversed);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("🔁 Palindrome Checker - Hacktoberfest 2025");
        System.out.print("Enter a word or phrase: ");
        String input = sc.nextLine();

        if (isPalindrome(input))
            System.out.println("✅ '" + input + "' is a palindrome!");
        else
            System.out.println("❌ '" + input + "' is not a palindrome.");

        sc.close();
    }
}
