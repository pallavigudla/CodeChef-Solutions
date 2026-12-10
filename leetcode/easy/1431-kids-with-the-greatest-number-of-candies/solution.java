class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int a =0;
        for(int i =0;i<candies.length;i++){
            int b = candies[i];
            if(a<b){
                a=b;
            }
        }
        List<Boolean> result = new ArrayList<>();
       for(int i=0;i<candies.length;i++){
        if(candies[i]+extraCandies >= a){
            result.add(true);
            }
        else{
            result.add(false);
        }
        }
        return result; 
    }
}