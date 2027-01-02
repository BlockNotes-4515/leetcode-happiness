class Solution {
    public int secondHighest(String s) {

        //From the string itself we fetch the second higest value
        int n=s.length();
        int max=-1;
        int second=-1;
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                int num=ch-'0';
                if(num>max){
                    second=max;
                    max=num;
                }else if(num>second && num<max){
                    second=num;
                }
            }
        }
        return second;
    }
}