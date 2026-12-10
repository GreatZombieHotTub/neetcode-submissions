//my trial i should just stop trying fcuking kill me 
class Solution {
    public String minWindow(String s, String t) {

        if(t.length()>s.length() || t.length()==0) return "";

        HashMap<Character, Integer> tmap=new HashMap<>();
        HashMap<Character, Integer> smap=new HashMap<>();

        for(int i=0; i<t.length(); i++){
            tmap.put(t.charAt(i), tmap.getOrDefault(t.charAt(i),0)+1);
        }
        String min="";
        
        
        int left=0;
        int right=0;
        for(right=0; right<s.length(); right++){
            char c=s.charAt(right);
            if(!tmap.containsKey(c) && right-left==0){
                left++;
                continue;
            }
            smap.put(c,smap.getOrDefault(c,0)+1);
            int found=0;
            while(true){
            for(char c1: tmap.keySet()){
                if(smap.getOrDefault(c1,0)>=tmap.get(c1)){
                    found=1;
                    }
                else{
                found=0;
                break;}}
            if(found==0) break;
            if(found==1 && (min.length()>right-left+1|| min.length()==0)){
            min=s.substring(left,right+1);}
            char c2=s.charAt(left);
            smap.put(c2, smap.get(c2)-1);
            if(smap.get(c2)<=0){
                smap.remove(c2);}
            left++;
                       
            }

        }
        return min;
    }
}
