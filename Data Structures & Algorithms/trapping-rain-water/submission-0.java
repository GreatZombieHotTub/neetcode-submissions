class Solution {
    public int trap(int[] height) {

        int left=0;
        int right=height.length-1;

        int ans=0;
        int lmax=height[left];
        int rmax=height[right];

        while(left<right){
            if(height[left]<height[right]){
                lmax=Math.max(lmax,height[left]);
                if(lmax-height[left]>0){
                    ans+=lmax-height[left];
                }
                left++;
            }
            else{
                rmax=Math.max(rmax,height[right]);
                if(rmax-height[right]>0){
                    ans+=rmax-height[right];
                }
                right--;
            }        
        }
        return ans;
        
    }
}
