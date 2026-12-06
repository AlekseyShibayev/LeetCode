package io.github.alekseyshibayev.programmingskills.p2;

/**
 * 28. Find the Index of the First Occurrence in a String
 * https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/?envType=study-plan-v2&envId=programming-skills
 */
public class Solution {

    public int strStr(String haystack, String needle) {
        int firstLength = haystack.length();
        String tempString = haystack;

        for (int i = 0; i < firstLength; i++) {
            if (tempString.length() == needle.length()) {
                if (tempString.equals(needle)) {
                    return i;
                } else {
                    return -1;
                }
            }

            if (tempString.startsWith(needle)) {
                return i;
            } else {
                tempString = removeHead(tempString, 1);
            }
        }

        return -1;
    }

    String removeHead(String source, int count) {
        return source.substring(count);
    }

}
