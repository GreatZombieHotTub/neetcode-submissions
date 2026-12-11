class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> stack=new Stack<>();

        for(String s:tokens){
            //if operator
            if(isOperator(s)){
                int a=stack.pop();
                int b=stack.pop();
                switch(s){
                    case "+": stack.push(a+b);
                    break;
                    case "-": stack.push(b-a);
                    break;
                    case "*": stack.push(b*a);
                    break;
                    case "/": stack.push(b/a);
                    break;
                    default: throw new IllegalArgumentException("invalid argument");
                }
            }
            else{
                stack.push(Integer.parseInt(s));
            }  
        }
        return stack.pop();
        
    }

    public boolean isOperator(String s){//method
        if(s.equals("*")|| s.equals("/") || s.equals("+") || s.equals("-")) return true;
        return false;
    }


}
