//brute force approach
class Solution {
    public boolean isPalindrome(String s) {

        StringBuilder sb=new StringBuilder();

        for(char c: s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                sb.append(Character.toLowerCase(c)); //can append char directly to sb
            }}

        s=sb.toString(); //THE ORDER MATTERS      
        String rev=sb.reverse().toString(); //sb.reverse() reverses sb ITSELF
        

        return s.equals(rev);
        
    }
}
