//M2 BUCKET o(n)
class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        if(nums.length==k) return nums;

        Map<Integer, Integer> count= new HashMap<>();

        for(int n: nums){
            count.put(n, count.getOrDefault(n,0)+1);
        }

        List<List<Integer>> bucket= new ArrayList<>();
        for(int i=0; i<nums.length+1; i++){
            bucket.add(new ArrayList<>());
        }

        for(int n: count.keySet()){ //building the bucket
            int a=count.get(n);
            bucket.get(a).add(n);
        }

        int res[]= new int[k];
        int index=0;

        for(int i=nums.length; i>0; i--){
            for(int n: bucket.get(i)){ //this loop wont run if array has no ele
              res[index]=n;
              index++;
              if(index==k) return res;
            }
        }
        return res;        
    }
}
