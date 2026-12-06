package io.github.alekseyshibayev.programmingskills.p2;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(value = {
//            "sadbutsad, sad, 0",
            "leetcode, leeto, -1"
    })
    void test(String haystack, String needle, int result) {
        assertThat(solution.strStr(haystack, needle)).isEqualTo(result);
    }

    @Test
    void removeHead() {
        Assertions.assertThat(solution.removeHead("abcd", 0)).isEqualTo("abcd");
        Assertions.assertThat(solution.removeHead("abcd", 1)).isEqualTo("bcd");
        Assertions.assertThat(solution.removeHead("abcd", 2)).isEqualTo("cd");
    }

}