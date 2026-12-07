class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        /*
        //Using the Bruete force approach
        int n=temperatures.length;
        int ans[]=new int[n];

        //Time Limit Exceeded beacuse taking too much time O(n^2)
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(temperatures[i]<temperatures[j]){
                    ans[i]=(j-i);
                    break;
                }
            }
        }
        return ans;
        */

        
        //Total length of the array
        int n=temperatures.length;
        int ans[]=new int[n];

        //Creating the main stack here
        Stack<Integer> stack=new Stack<>();

        //Now forward propogate the array and then store in new array of 'ans'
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