//TWO POINTER 2sumII
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        //have to sort it first
        for(int i=0; i<nums.length-1; i++){
            int small=i;
            for(int j=i+1; j<nums.length; j++){
                if(nums[small]>nums[j]){
                    small=j;
                }
            }
            int temp=nums[small];
            nums[small]=nums[i];
            nums[i]=temp;
        }

        List<List<Integer>> res= new ArrayList<>();

        for(int i=0; i<nums.length-2; i++){
            if(i!=0 && nums[i]==nums[i-1]) continue; //TO AVOID REPETITION
            int left=i+1;
            int right=nums.length-1;
            int target=0-nums[i];
            int sum;
            while(left<right){
                //if(left==i) left++;
                //if(right==i) right--;
                sum=nums[left]+nums[right];
                if(sum==target){ 
                    List<Integer> x=new ArrayList<>();
                    x.add(nums[i]);
                    x.add(nums[left]);
                    x.add(nums[right]);
                    res.add(x);
                    left++; right--;
                    while(left<right && nums[left]==nums[left-1]){ left++; }
                }
                
                else if(sum<target) left++;
                else if(sum>target) right--;
                
            }
        }
        return res;
    }
}
