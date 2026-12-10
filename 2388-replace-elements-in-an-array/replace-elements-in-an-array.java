class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        //Creating the HashMap here in this case
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=nums.length;

        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        //now replacing it with new index values from the operations
        for(int[] op:operations){

            int oldVal=op[0];
            int newVal=op[1];

            int index=map.get(oldVal);
            nums[index]=newVal;

            //Now updating the main 'nums' array here
            map.remove(oldVal);
            map.put(newVal,index);
        }
        return nums;
    }
}