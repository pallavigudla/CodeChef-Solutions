class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            int j = i;
            while (j < arr.length) {
                int k=i;
                int subSum=0;
                while (k <= j) {
                    subSum+=arr[k];
                    k++;
                }
                sum+=subSum;
                j+=2;
            }
        }
        return sum;
    }
}