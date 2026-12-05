class Solution {
    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set= new HashSet<>();
        for(int n: nums){
            set.add(n);
        }
        if(nums.length==0) return 0;
        int longest=0;
        int length=0;

        for(int n: set){
            if(!set.contains(n-1)){
                length=1;
                while(set.contains(n+length)){
                    length++;                    
                }          
            }
            longest=(longest>length?longest:length);
        }
        return longest;       
    }
}
