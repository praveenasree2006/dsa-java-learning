class Solution {
    public String sortString(String s) {
        int[] ar = new int[26];
        for (int i = 0; i < s.length(); i++) {
            ar[s.charAt(i) - 'a']++;
        }
        StringBuilder t = new StringBuilder();
        int x = 0;
        while (t.length() < s.length()) {
            if (x % 2 == 0) {
                for (int i = 0; i < 26; i++) {
                    if (ar[i] != 0) {
                        t.append((char) (i + 'a'));
                        ar[i]--;
                    }
                }
            } else {
                for (int i = 25; i >= 0; i--) {
                    if (ar[i] != 0) {
                        t.append((char) (i + 'a'));
                        ar[i]--;
                    }
                }
            }
            x++;
        }
        return t.toString();
    }
}