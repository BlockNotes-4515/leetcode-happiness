class Solution {
    public String trafficSignal(int timer) {
        
        //Using the basic simple approach using he if-else conditions here
        if(timer==0){
            return "Green";
        }
        else if(timer==30){
            return "Orange";
        }
        else if(timer>30 && timer<=90){
            return "Red";
        }else{
            return "Invalid";
        }
    }
}