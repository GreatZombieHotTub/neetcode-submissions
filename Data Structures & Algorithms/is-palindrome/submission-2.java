//TWO POINTER APPROACH
class Solution {
    public boolean isPalindrome(String s) {
        int left=0;
        int right=s.length()-1;
        //ruins the space complexity char[] arr= s.toCharArray();

        while(left<right){
            while(!Character.isLetterOrDigit(s.charAt(left)) && left<right)
             left++;
            while(!Character.isLetterOrDigit(s.charAt(right)) && left<right)
             right--;
            if(!(Character.toLowerCase(s.charAt(left))==Character.toLowerCase(s.charAt(right)))){
                return false;
            }
            left++;
            right--;
        }// trying to do everything with these pointers instead of first removing non alpha num to save space.

        return true;
        
        
    }
}
