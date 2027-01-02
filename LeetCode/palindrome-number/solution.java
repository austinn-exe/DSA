class Solution {
    public boolean isPalindrome(int y) {

        if (y < 0) {
            return false;
        }

        int rev = 0;
        int original_num = y;

        while (y > 0) {
            int rem = y % 10;
            y = y / 10;
            rev = rev * 10 + rem;
        }

        return original_num == rev;
    }
}