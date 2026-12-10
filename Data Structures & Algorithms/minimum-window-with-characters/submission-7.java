class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length() || t.length()==0) return "";

        HashMap<Character, Integer> tmap=new HashMap<>();
        HashMap<Character, Integer> smap=new HashMap<>();

        for(int i=0; i<t.length(); i++){
            tmap.put(t.charAt(i), tmap.getOrDefault(t.charAt(i),0)+1);
        }
        int minL=0;
        int minR=-1; // 0-0+1 is also a valid substring
        
        
        int left=0;
        int right=0;
        
        int unique=tmap.size(); //IMPORTANT
        int current=0;
        for(right=0; right<s.length(); right++){
            char c=s.charAt(right);
            smap.put(c,smap.getOrDefault(c,0)+1);
            if(tmap.containsKey(c) && smap.get(c).intValue()==tmap.get(c).intValue()){
                current++;
            }
            if(unique==current){
                while(unique==current){
                    if(minR==-1 || minR-minL+1>right-left+1){
                    minL=left;
                    minR=right;}
                    char c1=s.charAt(left);

                    if(tmap.containsKey(c1) && smap.get(c1).intValue()==tmap.get(c1).intValue()){
                    current--;
                     }
                    smap.put(c1, smap.getOrDefault(c1,0)-1);
                    if(smap.get(c1)<=0){
                        smap.remove(c1);
                    }
                    left++;
                }
            }  
    }
    return s.substring(minL, minR+1);
    }
}
