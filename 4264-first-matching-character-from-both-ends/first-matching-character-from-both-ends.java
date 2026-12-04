class Solution {
    public int firstMatchingIndex(String s) {

        //Approach-1: Using the simple base methods here
        int n=s.length();

        //Finding the first matching character index here 
        for(int i=0;i<n;i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                return i;
            }
        }
        return -1; 

        //Approach-2: We also used to imlement the 2-pointers here
        //using the left and right pointers
        /*
        int left=0;
        int right=s.length()-1;
        while(left<=right){
            if(s.charAt(left)==s.charAt(right)){
                return s.charAt(left);
            }
            left++;
            right--;
        }
        return -1; 
        */      
    }
}