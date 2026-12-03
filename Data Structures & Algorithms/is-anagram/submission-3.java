class Solution {
    public boolean isAnagram(String s, String t) {

        //M-2
        char[] arr1= s.toCharArray();
        char[] arr2= t.toCharArray();
        if(arr1.length!=arr2.length) return false;

        int count[]= new int[26];

        for(int i=0; i<arr1.length; i++){
            count[(int)arr1[i]-97]++;
        }
        for(int i=0; i<arr2.length; i++){
            count[(int)arr2[i]-97]--;
        }
        for(int i=0; i<26; i++){
            if(count[i]!=0) return false;
        }
        return true;
    }
}
