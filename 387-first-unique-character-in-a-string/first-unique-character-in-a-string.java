class Solution {
    public int firstUniqChar(String s) {

        //Making the hasmap here to contain the character and Integer frequencies
        Map<Character,Integer> map=new HashMap<>();
        int n=s.length();

        //Calculating the character frequencies occuring here
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        //Getting the index of the first unique characters here
        for(int i=0;i<n;i++){
            if(map.get(s.charAt(i))==1){
                return i;
            }
        }
        return -1;
    }
}