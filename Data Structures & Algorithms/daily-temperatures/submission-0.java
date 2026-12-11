class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        if(temperatures.length==0) return new int[0];

        int n=temperatures.length;

        Stack<Integer> stack=new Stack<>();
        int[] ans= new int[n];

        stack.push(n-1);
        ans[n-1]=0;

        for(int i=temperatures.length-2; i>=0; i--){
            while(!stack.isEmpty() && temperatures[i]>=temperatures[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                ans[i]=0;
            }
            else{
                ans[i]=stack.peek()-i;
            }
            stack.push(i);
        }
        return ans;
    }
}
