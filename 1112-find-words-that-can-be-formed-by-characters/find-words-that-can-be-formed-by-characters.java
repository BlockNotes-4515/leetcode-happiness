class Solution {
    public int countCharacters(String[] words, String chars) {

        //Creating the hashMap of the words here
        HashMap<Character,Integer>map=new HashMap<>();

        for(char c:chars.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int ans=0;

        //For the words we need to find the word fomation and its sum of words we have to return
        for(String word:words){
            Map<Character,Integer>map2=new HashMap<>();
            boolean valid=true;
            for(char ch:word.toCharArray()){
                map2.put(ch,map2.getOrDefault(ch,0)+1);
            }
            //Checking if the words value exceeding the give chars limit frequency
            for(char ch:word.toCharArray()){
                if(map.getOrDefault(ch,0)<map2.get(ch)){
                    valid=false;
                    break;
                }
            }
            if(valid){
                ans+=word.length();
            }
        }
        return ans;
    }
}