class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        //Using the Binary search approach
        int left=1;
        int right=0;
        for(int pile:piles){
            right=Math.max(right,pile);
        }
        while(left<right){
            int mid=left+(right-left)/2;
            int hours=0;
            for(int pile:piles){
                hours+=((long)pile+mid-1)/mid;
            }
            if(hours<=h){
                right=mid;
            }else{
                left=mid+1;
            }
        }
        return left;
    }
}