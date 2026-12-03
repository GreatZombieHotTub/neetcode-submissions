class Solution {
    public boolean hasDuplicate(int[] nums) {

        Set<Integer> ob1= new HashSet<>();
        for(int n: nums){
            if(ob1.contains(n)){
                return true;
            }
            else{
                ob1.add(n);
            }
        }
        return false;
        
    }
}