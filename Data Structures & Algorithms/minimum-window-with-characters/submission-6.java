//my trial i should just stop trying fcuking kill me 
class Solution {
    public String minWindow(String s, String t) {

        if(t.length()>s.length() || t.length()==0) return "";

        HashMap<Character, Integer> tmap=new HashMap<>();
        HashMap<Character, Integer> smap=new HashMap<>();

        for(int i=0; i<t.length(); i++){
            tmap.put(t.charAt(i), tmap.getOrDefault(t.charAt(i),0)+1);
        }
        //String min="";
        int minStart=0;
        int minEnd=-1;
        
        
        int left=0;
        int right=0;
        for(right=0; right<s.length(); right++){
            char c=s.charAt(right);
            /*if(!tmap.containsKey(c) && right-left==0){
                left++;
                continue;
            }*/ //i can remove this and it still works cause of the while loop later.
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
            if(found==1 && (minEnd-minStart+1>right-left+1|| minEnd==-1)){
            //min=s.substring(left,right+1);
            minStart=left;
            minEnd=right;}
            char c2=s.charAt(left);
            smap.put(c2, smap.get(c2)-1);
            if(smap.get(c2)<=0){
                smap.remove(c2);}
            left++;        
            }

        }
        String min=s.substring(minStart,minEnd+1);
        return min;
    }
}
