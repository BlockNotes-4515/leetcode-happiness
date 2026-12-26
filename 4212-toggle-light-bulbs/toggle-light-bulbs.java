class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        //Using of the HashSet here
        Set<Integer> set=new HashSet<>();

        for(int bulb:bulbs){
            if(set.contains(bulb)){
                set.remove(bulb);
            }else{
                set.add(bulb);
            }
        }
        //Showing the result in the form of the ArrayLists here given below
        List<Integer> ans=new ArrayList<>(set);
        Collections.sort(ans);
        return ans;
    }
}