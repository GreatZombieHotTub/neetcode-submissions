class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map= new HashMap<>();

        for(int i=0; i<nums.length; i++){
            map.put(nums[i], i); //storing the most recent index
        }
        int x;

        for(int i=0; i<nums.length; i++){
            x=target-nums[i];
            if(map.containsKey(x) && map.get(x)!=i){ //REMEMBER CONTAINSKEY
                return new int[] {i, map.get(x)}; //1
            }
        }
        return new int[0];    //2 REMEMBER, HOW TO RETURN ARRAY MADE IMMEDIATELY LIKE THIS
    }
}
     