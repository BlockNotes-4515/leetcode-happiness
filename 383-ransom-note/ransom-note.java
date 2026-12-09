class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        Map<Character,Integer>map=new HashMap<>();
        Map<Character,Integer>map2=new HashMap<>();
        int n=ransomNote.length();

        //Calculating the frequencies of magazine
        for(char c:magazine.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        //Calculating the frequencies of the ransomNote
        for(char ch:ransomNote.toCharArray()){
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }

        //Finding the ransomNote made uniquely from the main magazine there
        /*
        for(int i=0;i<n;i++){
            if(map.get(ransomNote.charAt(i))==map2.get(magazine.charAt(i))){
                return true;
            }
        }
        return false;
        */
        // Check whether magazine has enough characters
        for(char ch : ransomNote.toCharArray()) {

            if(map.getOrDefault(ch, 0) < map2.get(ch)) {
                return false;
            }
        }

        return true;
    }
}