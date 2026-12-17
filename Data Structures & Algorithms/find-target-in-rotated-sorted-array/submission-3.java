class Solution {
    public int search(int[] nums, int target) {
        int l=0;
        int h=nums.length-1;
        int mid;

        while(l<=h){
            mid=(l+h)/2;
            if(nums[mid]<nums[h]){
                h=mid;
            }
            else{
                l=mid+1;
            }
        }
        
        l=h;
        h=h-1;

        //binary search on 2 arrays
        int low=0;

        while(low<=h){
            mid=(low+h)/2;
            if(target==nums[mid]){
                return mid;
            }
            else if(target<nums[mid]){
                h=mid-1;
            }
            else{
                low=mid+1;
            }
        }

        h=nums.length-1;

        while(l<=h){
            mid=(l+h)/2;
            if(target==nums[mid]){
                return mid;
            }
            else if(target<nums[mid]){
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return -1;
    }
}
