
package edu.haramaya.cosc3053.day04;

import java.util.*;

public class TextTools {

    // TODO 4.1: Check palindrome
    public static boolean isPalindrome(String input) {

        StringBuilder clean = new StringBuilder();

        // Remove punctuation and spaces, and convert to lowercase
        for (int i = 0; i < input.length(); i++) {

            char ch = input.charAt(i);

            if (Character.isLetterOrDigit(ch)) {
                clean.append(Character.toLowerCase(ch));
            }
        }

        // Compare characters from both ends
        int left = 0;
        int right = clean.length() - 1;

        while (left < right) {

            if (clean.charAt(left) != clean.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    // TODO 4.2: Check anagram using frequency array
    public static boolean isAnagram(String s1, String s2) {

        // Ignore uppercase/lowercase differences
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();

        // Different lengths cannot be anagrams
        if (s1.length() != s2.length()) {
            return false;
        }

        int[] freq = new int[26];

        // Count characters in first string
        for (int i = 0; i < s1.length(); i++) {

            char ch = s1.charAt(i);

            if (ch < 'a' || ch > 'z') {
                return false;
            }
  
            freq[ch - 'a']++;
        }

        // Subtract characters in second string
        for (int i = 0; i < s2.length(); i++) {

            char ch = s2.charAt(i);

            if (ch < 'a' || ch > 'z') {
                return false;
            }

            freq[ch - 'a']--;
        }

        // Verify all frequencies are zero
        for (int count : freq) {

            if (count != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        System.out.println(
                "Is 'A man, a plan, a canal: Panama!' Palindrome? "
                        + isPalindrome("A man, a plan, a canal: Panama!")
        );

        System.out.println(
                "Are 'Listen' and 'Silent' Anagrams? "
                        + isAnagram("Listen", "Silent")
        );
    }
}

