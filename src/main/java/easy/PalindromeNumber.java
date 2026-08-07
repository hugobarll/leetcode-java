package easy;

public class PalindromeNumber {
    public boolean isPalindrome(int x) {

//        String strNum = String.valueOf(x);
//        String reverseString = new StringBuilder(strNum).reverse().toString();
//
//        return reverseString.equals(strNum);


//        if (x < 0) return false;
//        int y = x;
//        int z = 0;
//
//        while (y > 0) {
//            int aux = y % 10;
//            y /=  10;
//            z = z * 10 + aux;
//        }
//        return z == x;

        if (x < 0 || x % 10 == 0 && x != 0) return false;

        int reverseHalf = 0;

        while (x > reverseHalf) {
            reverseHalf = reverseHalf * 10 + x % 10;
            x /= 10;
        }
        return x == reverseHalf || x == reverseHalf / 10;
    }
}
