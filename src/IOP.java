
import java.util.Scanner;

public class IOP {

    // 1. Check whether two strings are Anagrams
    // Uses a frequency array of size 26 (no sorting)
    static boolean isAnagram(String a, String b) {

        a = a.toLowerCase();
        b = b.toLowerCase();

        if (a.length() != b.length()) {
            return false;
        }

        int[] freq = new int[26];

        // Increase frequency for first string
        for (int i = 0; i < a.length(); i++) {
            freq[a.charAt(i) - 'a']++;
        }

        // Decrease frequency for second string
        for (int i = 0; i < b.length(); i++) {
            freq[b.charAt(i) - 'a']--;
        }

        // Check whether all frequencies are zero
        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                return false;
            }
        }

        return true;
    }

    // 2. Compress repeated characters
    // Example: aaabbcdddd -> a3b2c1d4
    static String compress(String s) {

        StringBuilder result = new StringBuilder();

        int count = 1;

        for (int i = 0; i < s.length(); i++) {

            // Check whether next character is same
            if (i + 1 < s.length() &&
                    s.charAt(i) == s.charAt(i + 1)) {

                count++;

            } else {

                // Add character and its count
                result.append(s.charAt(i));
                result.append(count);

                count = 1;
            }
        }

        // Return original if compression is not shorter
        if (result.length() >= s.length()) {
            return s;
        }

        return result.toString();
    }

    // 3. Recursive Palindrome Check
    // Ignores spaces, punctuation and uppercase/lowercase
    static boolean isPalindrome(String s, int left, int right) {

        // Skip spaces and punctuation from left
        while (left < right &&
                !Character.isLetterOrDigit(s.charAt(left))) {
            left++;
        }

        // Skip spaces and punctuation from right
        while (left < right &&
                !Character.isLetterOrDigit(s.charAt(right))) {
            right--;
        }

        // Base condition
        if (left >= right) {
            return true;
        }

        // Compare characters ignoring case
        if (Character.toLowerCase(s.charAt(left)) !=
                Character.toLowerCase(s.charAt(right))) {
            return false;
        }

        // Recursive call
        return isPalindrome(s, left + 1, right - 1);
    }

    // 4. Method Overloading

    // Count occurrences of a character
    static int count(String s, char ch) {

        int total = 0;

        for (int i = 0; i < s.length(); i++) {

            if (Character.toLowerCase(s.charAt(i)) ==
                    Character.toLowerCase(ch)) {
                total++;
            }
        }

        return total;
    }

    // Count occurrences of a word or substring
    static int count(String s, String word) {

        int total = 0;

        if (word.length() == 0) {
            return 0;
        }

        s = s.toLowerCase();
        word = word.toLowerCase();

        int index = 0;

        // Find substring using indexOf()
        while ((index = s.indexOf(word, index)) != -1) {

            total++;

            // Move forward to avoid overlapping matches
            index += word.length();
        }

        return total;
    }

    // 5. Reverse order of words without using split()
    static String reverseWords(String s) {

        StringBuilder result = new StringBuilder();

        int i = s.length() - 1;

        while (i >= 0) {

            // Skip extra spaces
            while (i >= 0 && s.charAt(i) == ' ') {
                i--;
            }

            if (i < 0) {
                break;
            }

            int end = i;

            // Find beginning of current word
            while (i >= 0 && s.charAt(i) != ' ') {
                i--;
            }

            // Add a space between words
            if (result.length() > 0) {
                result.append(" ");
            }

            // Append word using StringBuilder
            result.append(s.substring(i + 1, end + 1));
        }

        return result.toString();
    }

    // 6. Count vowels using recursion (no loops)
    static int countVowels(String s, int index) {

        // Base condition
        if (index == s.length()) {
            return 0;
        }

        char ch = Character.toLowerCase(s.charAt(index));

        int current = 0;

        // Check whether character is a vowel
        if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u') {
            current = 1;
        }

        // Recursive call
        return current + countVowels(s, index + 1);
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Anagram
        System.out.print("Enter two words: ");
        String a = sc.next();
        String b = sc.next();

        System.out.println("Anagram: " + isAnagram(a, b));

        sc.nextLine(); // Clear input buffer

        // 2. String Compression
        System.out.print("Enter string to compress: ");
        String str = sc.nextLine();

        System.out.println("Compressed: " + compress(str));

        // 3. Palindrome
        System.out.print("Enter sentence: ");
        String sentence = sc.nextLine();

        System.out.println("Palindrome: " +
                isPalindrome(sentence, 0, sentence.length() - 1));

        // 4. Method Overloading
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        System.out.println("Count of 'a' = " + count(text, 'a'));

        System.out.println("Count of \"java\" = " +
                count(text, "java"));

        // 5. Reverse Words
        System.out.print("Enter sentence: ");
        String sentence2 = sc.nextLine();

        System.out.println("Reversed words: " +
                reverseWords(sentence2));

        // 6. Recursive Vowel Count
        System.out.print("Enter string: ");
        String vowelText = sc.nextLine();

        System.out.println("Vowels (recursive) = " +
                countVowels(vowelText, 0));

        sc.close();
    }
}
