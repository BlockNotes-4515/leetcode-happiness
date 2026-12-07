class Solution {
    public int minimumBuckets(String hamsters) {

        int n=hamsters.length();
        char[] arr=hamsters.toCharArray();
        int count=0;
        for(int i=0;i<n;i++){
            if(arr[i]=='H'){

                //Already fed by the left bucket
                if(i>0 && arr[i-1]=='B'){
                    continue;
                }
                //Place the bucket on the right
                else if(i+1<n && arr[i+1]=='.'){
                    arr[i+1]='B';
                    count++;
                }
                //Placing the bucket on the left
                else if(i>0 && arr[i-1]=='.'){
                    arr[i-1]='B';
                    count++;
                }
                //No where we have to place the bucket there
                else{
                    return -1;
                }
            }
        }
        return count;
    }
}