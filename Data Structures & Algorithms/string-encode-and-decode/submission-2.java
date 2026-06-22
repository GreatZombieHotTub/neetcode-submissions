class Solution {

    public String encode(List<String> strs) {

        if(strs.size()==0){
            return Character.toString((char)258);
        }



       StringBuilder sb= new StringBuilder();
       for(String s: strs){
        sb.append((char)257).append(s);
       }

       sb.deleteCharAt(0);
       return sb.toString();


    }

    public List<String> decode(String str) {

        if(str.equals(Character.toString((char)258))){
            return new ArrayList();
        }

        String a= Character.toString((char)257);
        return Arrays.asList(str.split(a, -1));



    }
}
