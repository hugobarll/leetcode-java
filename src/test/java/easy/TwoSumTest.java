package easy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class TwoSumTest {

    @Test
    void returnIndex() {

        TwoSum solution = new TwoSum();

        int[] result = solution.twoSum(
                new int[]{2,7,11,15},
                9
        );

        assertArrayEquals(
                new int[]{0,1},
                result
        );

    }
}