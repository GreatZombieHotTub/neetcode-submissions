//TWO POINTER APPROACH
class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        char[] arr= s.toCharArray();

        while(left<right){
            while(!Character.isLetterOrDigit(arr[left]) && left<right)
             left++;
            while(!Character.isLetterOrDigit(arr[right]) && left<right)
             right--;
            if(!(Character.toLowerCase(arr[left])==Character.toLowerCase(arr[right]))){
                return false;
            }
            left++;
            right--;
        }// trying to do everything with these pointers instead of first removing non alpha num to save space.

        return true;
        
        
    }
}
