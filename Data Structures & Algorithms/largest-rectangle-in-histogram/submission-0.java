class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack=new Stack<>();
        int maxArea=0;
        int n=heights.length;

        for(int i=0; i<=n; i++){
            int curr=(i==n)? 0:heights[i]; //because i want it to pop
            //if(!stack.isEmpty() && heights[stack.peek()]>curr){
                while(!stack.isEmpty() && heights[stack.peek()]>curr){
                    int height=heights[stack.pop()];
                    int width=stack.isEmpty()? i: i-stack.peek()-1;
                    int area=height*width;
                    maxArea=Math.max(maxArea,area);
                }

            
            stack.push(i);
        }

      return maxArea;  
    }
    
}
