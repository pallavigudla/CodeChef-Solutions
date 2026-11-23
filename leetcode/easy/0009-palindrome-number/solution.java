class Solution {
    public boolean isPalindrome(int x) {
         String a = String.valueOf(x);

        String b = new StringBuilder(a).reverse().toString();

        if (a.equals(b)) {
            return true;
        } else {
            return false;
        }
    }
}