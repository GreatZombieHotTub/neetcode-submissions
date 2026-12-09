//solution using arrays
//chatgpted this IGNORE IT!!!!
class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int w = s1.length();
        if (w > s2.length()) return false;

        int[] count = new int[26];
        int[] s2count = new int[26];

        for (int i = 0; i < w; i++) {
            count[s1.charAt(i) - 'a']++;
            s2count[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(count, s2count)) return true;

        for (int i = w; i < s2.length(); i++) {
            int c1 = s2.charAt(i - w) - 'a';
            int c2 = s2.charAt(i) - 'a';

            s2count[c1]--;
            s2count[c2]++;

            if (Arrays.equals(count, s2count)) return true;
        }

        return false;
    }
}