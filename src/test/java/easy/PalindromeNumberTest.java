package easy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PalindromeNumberTest {

    @Test
    void palindromeTest() {

        PalindromeNumber solution = new PalindromeNumber();

        assertTrue(solution.isPalindrome(121));

    }

    @Test
    void palindromeTest1() {
        PalindromeNumber solution = new PalindromeNumber();

        assertFalse(solution.isPalindrome(-121));
    }

    @Test
    void palindromeTest2() {
        PalindromeNumber solutin = new PalindromeNumber();

        assertFalse(solutin.isPalindrome(10));
    }
}
