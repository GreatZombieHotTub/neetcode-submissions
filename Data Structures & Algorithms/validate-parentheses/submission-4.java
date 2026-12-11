class Solution {
    public boolean isValid(String s) {
       // if(s.length()<=1) return false;

        Stack<Character> stack=new Stack<>();

        for(int i=0; i<s.length(); i++){
            char c=s.charAt(i);
            if(c=='[' || c=='{' || c=='('){
                stack.push(c);
                continue;
            }
            if(stack.isEmpty()) return false;
            
            char c1=stack.pop();
            switch(c){
                case ']':
                if(!(c1=='[')) return false;
                break;
                case '}':
                if(!(c1=='{')) return false;
                break;
                case ')':
                if(!(c1=='(')) return false;
                break;
                default: return false;
            }
        }
        return stack.isEmpty();
        
    }
}
