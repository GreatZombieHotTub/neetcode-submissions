class Solution {
    public int maxArea(int[] heights) {

        int max=0;
        int l=0;
        int r=heights.length-1;

        while(l<r){
            int area=(heights[l]>heights[r]?heights[r]:heights[l])*(r-l);
            if(area>max) max=area;
            if(heights[l]>heights[r]) r--;
            else l++;            
        }
        return max;
        
    }
}
