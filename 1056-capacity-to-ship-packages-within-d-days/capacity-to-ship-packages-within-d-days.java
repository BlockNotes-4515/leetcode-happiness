class Solution {
    public int shipWithinDays(int[] weights, int days) {

        int low=0;
        int high=0;
        for(int weight:weights){
            low=Math.max(low,weight);
            high+=weight;
        }
        int ans=high;
        while(low<=high){
            int mid=low+(high-low)/2;
            int daysNeeded=1;
            int currentLoad=0;

            //Now, getting how many needed to require to ship the packages
            for(int weight:weights){
                if(currentLoad+weight<=mid){
                    currentLoad+=weight;
                }else{
                    daysNeeded++;
                    currentLoad=weight;
                }
            }
            //Now, checking if it comes and shipped with given days
            if(daysNeeded<=days){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
        return ans;
    }
}