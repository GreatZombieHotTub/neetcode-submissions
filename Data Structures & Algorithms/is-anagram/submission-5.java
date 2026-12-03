class Solution {
    public boolean isAnagram(String s, String t) {


       //M3
       HashMap<Character, Integer> S= new HashMap<>();
       HashMap<Character, Integer> T= new HashMap<>();
       char[] s1= s.toCharArray();
       char[] t1= t.toCharArray();
       if(s1.length!=t1.length) return false;

       for(int i=0; i<s1.length; i++){
        int a= S.getOrDefault(s1[i],0);
        S.put(s1[i], a+1);
        int b= T.getOrDefault(t1[i],0);
        T.put(t1[i], b+1);
       }
       return S.equals(T);
    }
}
