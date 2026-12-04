class Solution {
    public boolean isValid(String s) {
        
        /*
        Stack<Character> stack=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='(' || ch=='{' || ch=='['){
                stack.push(ch);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
                else if(stack.peek()=='(' && ch==')'){
                    stack.pop();
                }
                else if(stack.peek()=='{' && ch=='}'){
                    stack.pop();
                }
                else if(stack.peek()=='[' && ch==']'){
                    stack.pop();
                }
                else{
                    return false;
                }
            }
        }
        return stack.isEmpty();
        */

        Stack<Character> stack=new Stack<>();
        int len=s.length();

        //Entering the character of the strings inside the stack
        for(int i=0;i<len;i++){
            char ch=s.charAt(i);
            if(ch=='(' || ch=='[' || ch=='{'){
                stack.push(ch);
            }
            else{
                if(stack.isEmpty()){
                    return false;
                }
                else if(stack.peek()=='(' && ch==')'){
                    stack.pop();
                }
                else if(stack.peek()=='[' && ch==']'){
                    stack.pop();
                }
                else if(stack.peek()=='{' && ch=='}'){
                    stack.pop();
                }
                else{
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}