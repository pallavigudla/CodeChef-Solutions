class Solution {
    public int reverse(int x) {
        int num =0;
        while(x!=0){
            int r = x%10;
            x = x/10;
            if (num > Integer.MAX_VALUE / 10 ||  (num == Integer.MAX_VALUE / 10 && r > 7)){
                return 0;
            }
            if (num < Integer.MIN_VALUE / 10 ||  (num == Integer.MIN_VALUE / 10 && r < -8)){
                return 0;
            }
            num = num*10+r;
        }
        return num;
    }
}