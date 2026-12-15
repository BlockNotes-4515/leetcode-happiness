class Solution {
    public int minDays(int[] bloomDay, int m, int k) {

        int n=bloomDay.length;
        if((long)m*k>n){
            return -1;
        }
        int left=Integer.MAX_VALUE;
        int right=Integer.MIN_VALUE;
        for(int day:bloomDay){
            left=Math.min(left,day);
            right=Math.max(right,day);
        }

        while(left<right){
            int mid=left+(right-left)/2;
            int bouquets=0;
            int flowers=0;
            for(int day:bloomDay){
                if(day<=mid){
                    flowers++;
                    if(flowers==k){
                        bouquets++;
                        flowers=0;
                    }
                }
                else{
                    flowers=0;
                }
            }
            //Checking the bouquets made from adjacent flowers
            if(bouquets>=m){
                right=mid;
            }else{
                left=mid+1;
            }
        }
        return left;
    }
}