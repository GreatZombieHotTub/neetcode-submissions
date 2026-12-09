class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s1.length()>s2.length()) return false;       

        HashMap<Character, Integer> count=new HashMap<>();
        for(char c: s1.toCharArray()){
            count.put(c, count.getOrDefault(c, 0)+1);
        }
        //FIXED WINDOW QUESTION BECAUSE WE KNOW SIZE OF S1 YOU FUCKTARD
        HashMap<Character, Integer> s2count=new HashMap<>();
        int w=s1.length();
        for(int i=0; i<s1.length(); i++){
            s2count.put(s2.charAt(i), s2count.getOrDefault(s2.charAt(i),0)+1);
        }
        
        if(count.equals(s2count)) return true;

        for(int i=w; i<s2.length(); i++){
            char c1=s2.charAt(i-w);
            char c2=s2.charAt(i);

            s2count.put(c1, s2count.get(c1)-1);
            //REMOVE things or hashmap will see it as a key, what fucketry is this
            if(s2count.get(c1)==0){
                s2count.remove(c1);
            }
            s2count.put(c2, s2count.getOrDefault(c2,0)+1);

            if(count.equals(s2count)) return true;
        }
        return false;    
        
    }
}
