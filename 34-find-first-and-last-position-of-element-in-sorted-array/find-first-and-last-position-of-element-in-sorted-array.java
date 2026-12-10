class Solution {
    public int[] searchRange(int[] nums, int target) {

        int first=-1;
        int last=-1;

        //Finding theindex of the first number occurrences
        int n=nums.length;
        int left=0;
        int right=n-1;
        while(left<=right){
            int mid=left+(right-left)/2;

            if(nums[mid]==target){
                first=mid;
                right=mid-1;
            }
            else if(nums[mid]<target){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }

        //Finding the index of the last number occurrences in an array
        left=0;
        right=n-1;
        while(left<=right){
            int mid=left+(right-left)/2;

            if(nums[mid]==target){
                last=mid;
                left=mid+1;
            }
            else if(nums[mid]<target){
                left=mid+1;
            }else{
                right=mid-1;
            }
        }
        return new int[]{first,last};
    }
}