class Solution {
    public int numberOfMatches(int n) {
        int sum =0;
        while(n!=1){
            if(n%2==0){
                int a =n/2;
                int b =n/2;
                sum +=a;
                n = b;
            }
            else{
                int a =(n-1)/2;
                int b =(n-1)/2 +1;
                sum +=a;
                n =b;
            }
        }
        return sum;
    }
}