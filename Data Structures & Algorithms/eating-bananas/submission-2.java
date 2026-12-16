//taking O(nlogm) time
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int lowk=1;
         int highk = 0;

        for (int p : piles) {
            highk = Math.max(highk, p);
        }
        //int k=0;

        while(lowk<=highk){
            int midk=(lowk+highk)/2;
            long total=0;
            for(int p:piles){
                total+=(int) Math.ceil((double)p/midk);
            }
            if(total<=h){
                highk=midk-1;
                //k=midk;
            }
            else{
                lowk=midk+1;

            }
        }
        //return k;
        return lowk;

    }
}
