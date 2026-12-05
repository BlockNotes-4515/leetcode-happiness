class Solution {
    public int[] nextGreaterElements(int[] nums) {

        //Total Length of the nums
        int n=nums.length;
        int ans[]=new int[n];

        //Creating the main stack here
        Stack<Integer> st=new Stack<>();

        for(int i=2*n-1;i>=0;i--){
            int idx=(i%n);
            while(!st.isEmpty() && st.peek()<=nums[idx]){
                st.pop();
            }
            if(i<n){
                if(st.isEmpty()){
                    ans[idx]=-1;
                }else{
                    ans[idx]=st.peek();
                }
            }
            st.push(nums[idx]);
        }
        return ans;
    }
}