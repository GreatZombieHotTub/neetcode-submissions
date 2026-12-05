class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] res= new int[nums.length];

        int a, b;
        a=1;

        for(int i=0; i<nums.length; i++){
            res[i]=a;
            a=a*nums[i];
        }

        b=1;

        for(int i=nums.length-1; i>=0; i--){
            res[i]= res[i]*b;
            b=b*nums[i];
        }
        return res;
        
    }
}  
