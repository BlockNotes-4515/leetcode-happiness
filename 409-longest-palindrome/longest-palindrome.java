class Solution {
    public int longestPalindrome(String s) {

        //Creating the hasmap of the string to store it's frequencies
        Map<Character,Integer>map=new HashMap<>();

        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }

        //We, have to count the longest palindrome here 
        int count=0;
        boolean oddFound=false;
        for(int freq:map.values()){
            if(freq%2==0){
                count+=freq;
            }else{
                count+=freq-1;
                oddFound=true;
            }
        }
        if(oddFound){
            count++;
        }
        return count;
    }
}