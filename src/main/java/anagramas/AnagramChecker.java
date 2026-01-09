package anagramas;

import java.util.Arrays;

public class AnagramChecker {

    public static void main(String[] args) {

        String word1 = "roma";
        String word2 = "amor";

        boolean result = areAnagrams(word1, word2);

        if (result) {
            System.out.println("The words are anagrams.");
        } else {
            System.out.println("The words are NOT anagrams.");
        }
    }

    public static boolean areAnagrams(String word1, String word2) {

        if (word1.equals(word2)) {
            return false;
        }

        if (word1.length() != word2.length()) {
            return false;
        }

        char[] letters1 = word1.toCharArray();
        char[] letters2 = word2.toCharArray();

        Arrays.sort(letters1);
        Arrays.sort(letters2);

        return Arrays.equals(letters1, letters2);
    }
}
