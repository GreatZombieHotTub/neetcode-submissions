class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m=matrix.length;
        int n=matrix[0].length;

        int lrow=0;
        int hrow=m-1;
        int midrow;

        while(lrow<=hrow){
            midrow=(lrow+hrow)/2;
            int l=0;
            int h=n-1;
            while(l<=h){
                int mid=(l+h)/2;
                int val=matrix[midrow][mid];
                if(val==target){
                    return true;
                }
                else if(target<val){ h=mid-1;}
                else{ l=mid+1;}
            }

            if(target<matrix[midrow][0]){
                hrow=midrow-1;
            }
            else if(target>matrix[midrow][n-1]){
                lrow=midrow+1;
            }
            else{ return false;}
        }
        return false;
    }
}
