class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        if(nums==null || nums.length==0 || k<=0){
            return new int[0];
        }
        
        int n=nums.length;
        int[] res= new int[n-k+1];

        Deque<Integer> dq=new LinkedList<>();
        int count=0;

        for(int i=0; i<n; i++){

            while(!dq.isEmpty() && dq.peekLast()<=i-k){
                dq.pollLast();
            }// step 4

            while(!dq.isEmpty() && nums[dq.peekFirst()]<nums[i]){
                dq.pollFirst();
            } //step 2

            dq.addFirst(i); //nums[i] step 1

            if(i>=k-1){ //step 3
                res[count++]=nums[dq.peekLast()];
            }

        }
        return res;
    }
}
