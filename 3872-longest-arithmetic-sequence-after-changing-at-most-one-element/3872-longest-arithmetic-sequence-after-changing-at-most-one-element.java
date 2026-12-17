class Solution {
    public int longestArithmetic(int[] a) {
        int n = a.length;
        int[] left = new int[n], right = new int[n];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        for (int i = 1; i < n; i++) {
            left[i] = 2;
            if (i >= 2 && a[i] - a[i - 1] == a[i - 1] - a[i - 2])
                left[i] = left[i - 1] + 1;
        }
        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;
            if (i + 2 < n && a[i + 1] - a[i] == a[i + 2] - a[i + 1])
                right[i] = right[i + 1] + 1;
        }

        int ans = Math.max(right[1] + 1, left[n - 2] + 1);

        for (int i = 1; i < n - 1; i++) {
            ans = Math.max(ans, left[i - 1] + 1);
            ans = Math.max(ans, right[i + 1] + 1);

            int gap = a[i + 1] - a[i - 1];
            if (gap % 2 == 0) {
                int d = gap / 2;
                int L = 1, R = 1;
                if (i >= 2 && a[i - 1] - a[i - 2] == d) L = left[i - 1];
                if (i + 2 < n && a[i + 2] - a[i + 1] == d) R = right[i + 1];
                ans = Math.max(ans, L + 1 + R);
            }
        }

        return ans;
    }
}