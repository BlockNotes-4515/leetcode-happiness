class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        //Bruete Force Approach
        /*
        int n=temperatures.length;
        int ans[]=new int[n];
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(temperatures[i]<temperatures[j]){
                    ans[i]=j-i;
                    break;
                }
            }
        }
        return ans; 
        */
        //We, use the optimized approach using the stack data strutures
        int n=temperatures.length;
        int ans[]=new int[n];

        //Creating the stack here
        Stack<Integer> stack=new Stack<>();

        //Forwarding the loops in forward-moving
        for(int i=0;i<n;i++){
            while(!stack.isEmpty() && temperatures[i]>temperatures[stack.peek()]){
                int index=stack.pop();
                ans[index]=i-index;
            }
            stack.push(i);
        }
        return ans;  
    }
}