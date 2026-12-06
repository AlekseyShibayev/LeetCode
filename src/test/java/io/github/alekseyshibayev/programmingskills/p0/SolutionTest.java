package io.github.alekseyshibayev.programmingskills.p0;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;


public class SolutionTest {

    Solution solution = new Solution();

    @ParameterizedTest
    @CsvSource(value = {
            "abc, pqr, apbqcr",
            "ab, pqrs, apbqrs",
            "abcd, pq, apbqcd",
    })
    void test(String word1, String word2, String result) {
        assertThat(solution.mergeAlternately(word1, word2)).isEqualTo(result);
    }

}
