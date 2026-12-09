class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {

        //Creating the Hashmap for the magazine and the ransomNote
        Map<Character,Integer> map=new HashMap<>();
        Map<Character,Integer>map2=new HashMap<>();

        //Putting all frequencies of the magazine first
        for(char c:magazine.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        //Putting all the frequencies of the ransomNote second
        for(char ch:ransomNote.toCharArray()){
            map2.put(ch,map2.getOrDefault(ch,0)+1);
        }
        //Check wether the magazine have enough character in the ransomNote part of the creation
        //int n=ransomNote.length();
        for(char ch:ransomNote.toCharArray()){
            if(map.getOrDefault(ch,0)<map2.get(ch)){
                return false;
            }
        }
        return true;
    }
}