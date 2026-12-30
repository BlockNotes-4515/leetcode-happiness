class Solution {
    public String kthDistinct(String[] arr, int k) {

        HashMap<String,Integer> map=new HashMap<>();
        int n=arr.length;
        
        //Putting down all the frequencies of the array here
        for(int i=0;i<n;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        //Now getting the distinct values of the string here
        for(int i=0;i<n;i++){

            if(map.get(arr[i])==1){
                k--;
                if(k==0){
                    return arr[i];
                }
            }
        }
        return "";
    }
}