class Solution {
    public int balancedStringSplit(String s) {
        int a = 0, b = 0;
        int cnt = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'R') a++;
            if (s.charAt(i) == 'L') b++;
            if (a == b) {
                a = 0;
                b = 0;
                cnt++;
            }
        }
        return cnt;
    }
}