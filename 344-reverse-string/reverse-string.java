class Solution {
    public void reverseString(char[] s) {

        /*
        String rev="";
        int l=s.length-1;

        //Entering the reverse items in 'rev'
        for(int i=l;i>=0;i--){
            rev+=s[i];
        }
        //simple pring the reverse character of the string characters here
        for(int i=0;i<s.length;i++){
            s[i]=rev.charAt(i);
        }
        */
        //Using by the second approach by using the stack
        Stack<Character> st=new Stack<>();
        int l=s.length;

        //Entering the items inside the stack
        for(int i=0;i<l;i++){
            st.push(s[i]);
        }
        //Showing the reverse of string character by using the stack 'LIFO' methods
        for(int i=0;i<l;i++){
            s[i]=st.pop();
        }
        
    }
}