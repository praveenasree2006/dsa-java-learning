class Solution {
    public int minCostToMoveChips(int[] pos) {
        int n = pos.length;
        int a = 0, b = 0;
        for (int i = 0; i < n; i++) {
            if (pos[i] % 2 == 0) a++;
            else b++;
        }
        return a > b ? b : a;
    }
}