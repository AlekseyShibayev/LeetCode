package io.github.alekseyshibayev.programmingskills.p1;

import java.util.HashMap;
import java.util.Map;

/**
 * 389. Find the Difference
 * https://leetcode.com/problems/find-the-difference/?envType=study-plan-v2&envId=programming-skills
 */
public class Solution {

    public char findTheDifference(String s, String t) {
        if (s == null || s.isEmpty()) {
            return t.charAt(0);
        }
        if (t == null || t.isEmpty()) {
            return s.charAt(0);
        }

        Map<Character, Integer> sMap = toMap(s);
        Map<Character, Integer> tMmap = toMap(t);

        if (s.length() > t.length()) {
            return getChar(sMap, tMmap);
        } else {
            return getChar(tMmap, sMap);
        }
    }

    private Map<Character, Integer> toMap(String string) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < string.length(); i++) {
            char c = string.charAt(i);
            Integer count = map.get(c);
            if (count == null) {
                map.put(c, 1);
            } else {
                map.put(c, count + 1);
            }
        }
        return map;
    }

    private char getChar(Map<Character, Integer> longest,  Map<Character, Integer> shortest) {
        for (Map.Entry<Character, Integer> entry : longest.entrySet()) {

            Character key = entry.getKey();
            Integer longestValue = entry.getValue();

            Integer shortestValue = shortest.get(key);
            if (shortestValue == null) {
                return key;
            } else {
                if (shortestValue < longestValue) {
                    return key;
                }
            }
        }

        throw new IllegalArgumentException();
    }

}
