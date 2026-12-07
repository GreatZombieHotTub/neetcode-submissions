//HASHING 2sumI
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        Arrays.sort(nums);
        
        /*for(int i=0; i<nums.length; i++){ //building the hashmap
            map.put(nums[i],i);
        }*/
        //CREATE HASHMAP FOR EACH LOOP
    

    List<List<Integer>> list=new ArrayList<>();

    for(int i=0; i<nums.length-2; i++){
        if(i!=0 && (nums[i]==nums[i-1])) continue;
        int target=0-nums[i];

        HashMap<Integer, Integer> map=new HashMap<>();
        for(int k=i+1; k<nums.length; k++){
            map.put(nums[k], k);
        }
        for(int j=i+1; j<nums.length-1; j++){
            if(j>i+1 && nums[j]==nums[j-1]) continue;
            int find=target-nums[j];
            if(map.containsKey(find) && map.get(find)>j){ //replace != with >
                List<Integer> x=new ArrayList<>();
                x.add(nums[i]);
                x.add(nums[j]);
                x.add(nums[map.get(find)]);
                list.add(x);
            }
        }
        /*for(int n: map.keySet()){
            if(map.get(n)<=i) map.remove(n);
        }*/
    }
    return list;
}}
