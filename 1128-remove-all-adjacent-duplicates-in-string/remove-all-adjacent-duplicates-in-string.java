class Solution {
    public String removeDuplicates(String s) {

        //Creating the stack here to store the items and get unique items here
        Stack<Character>stack=new Stack<>();
        int l=s.length();

        //Entering the items inside the stack
        for(int i=0;i<l;i++){
            if(stack.isEmpty()){
                stack.push(s.charAt(i));
                continue;
            }
            if(stack.peek()==s.charAt(i)){
                stack.pop();
                continue;
            }
            stack.push(s.charAt(i));
        }

        //Creating the result to store and shows reverse of it's items
        StringBuilder result=new StringBuilder();
        while(!stack.isEmpty()){
            result.append(stack.pop());
        }
        return result.reverse().toString();
    }
}