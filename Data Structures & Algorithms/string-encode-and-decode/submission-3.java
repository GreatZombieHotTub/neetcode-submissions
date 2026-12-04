class Solution {

    public String encode(List<String> strs) {

        if(strs.size()==0){
            char c= (char)257;
            return Character.toString(c);
        }

        StringBuilder sb= new StringBuilder();
        char a= (char)258;

        for(String s: strs){
            sb.append(a);
            sb.append(s);
        }
        sb.delete(0,1);

        String s= new String(sb);
        return s;

    }

    public List<String> decode(String str) {

        if(str.equals(Character.toString((char)257))){
            return new ArrayList<>();
        }
        
        char a= (char)258;
        String[] x= str.split(Character.toString(a), -1);
        ArrayList<String> y= new ArrayList<>();
        for(String s: x){
            y.add(s);
        }
        return y;

    }
}
