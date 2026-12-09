class Solution {
    public int characterReplacement(String s, int k) {

        HashMap<Character,Integer> count=new HashMap<>();

        int left=0;
        int right=0;
        int max=0; //char with max count
        int len=0; //length of the window
        int ans=0;
        for(right=0; right<s.length(); right++){            
            count.put(s.charAt(right), count.getOrDefault(s.charAt(right),0)+1);
            max=Math.max(max, count.get(s.charAt(right)));
            len=right-left+1;
            if(len-max>k){
                count.put(s.charAt(left),count.get(s.charAt(left))-1);
                left++;
            }
            len=right-left+1;
            ans=Math.max(max,len);          
        }
        return ans;
        
    }
}
