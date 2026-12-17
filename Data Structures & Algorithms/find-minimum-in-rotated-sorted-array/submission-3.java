class Solution {
    public int findMin(int[] nums) {
        int l=0;
        int h=nums.length-1;

        while(l<=h){
            int mid=(l+h)/2;
            if(nums[mid]<nums[h]){
                h=mid;
            }
            /*else if(nums[mid]>nums[h]){
                l=mid+1;
            }
            else{
                break;
            }*/
            else{
                l=mid+1;
            }
        }
        //if i want i can do this
        //l=l==0?0:l-1; //0 to l
        //r to n

        //return nums[h];
        return nums[h];

        
        
    }
}
