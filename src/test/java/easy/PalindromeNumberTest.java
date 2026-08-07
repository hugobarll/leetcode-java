package easy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class PalindromeNumberTest {

    @Test
    void palindromeTest() {

        PalindromeNumber solution = new PalindromeNumber();

        assertTrue(solution.isPalindrome(121));

    }
}
