//solution using arrays

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int w = s1.length();
        if (w > s2.length()) return false;

        int[] count = new int[26];

        for (int i = 0; i < w; i++) {
            count[s1.charAt(i) - 'a']++;
            count[s2.charAt(i) - 'a']--;
        }

        int mismatches = 0;
        for (int c : count) {
            if (c != 0) mismatches++;
        }

        if (mismatches == 0) return true;

        for (int i = w; i < s2.length(); i++) {
            int c1 = s2.charAt(i - w) - 'a'; // Leaving the window
            int c2 = s2.charAt(i) - 'a';     // Entering the window

            if (count[c1] == 0) mismatches++;
            count[c1]++;
            if (count[c1] == 0) mismatches--;

            if (count[c2] == 0) mismatches++;
            count[c2]--;
            if (count[c2] == 0) mismatches--;

            if (mismatches == 0) return true;
        }

        return false;
    }
}