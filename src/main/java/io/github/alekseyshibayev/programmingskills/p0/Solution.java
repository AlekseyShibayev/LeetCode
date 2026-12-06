package io.github.alekseyshibayev.programmingskills.p0;

/**
 * 1768. Merge Strings Alternately
 * https://leetcode.com/problems/merge-strings-alternately/description/?envType=study-plan-v2&envId=programming-skills
 */
public class Solution {

    public String mergeAlternately(String word1, String word2) {
        StringBuilder result = new StringBuilder();
        int word1Length = word1.length();
        int word2Length = word2.length();

        int min = Integer.min(word1Length, word2Length);

        for (int i = 0; i < min; i++) {
            result.append(word1.charAt(i));
            result.append(word2.charAt(i));
        }

        if (word1Length != word2Length) {
            String longest;
            if (word1Length > word2Length) {
                longest = word1;
            } else {
                longest = word2;
            }
            result.append(longest.substring(min));
        }

        return result.toString();
    }

}
