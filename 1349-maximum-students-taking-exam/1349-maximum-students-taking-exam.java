class Solution {
    public int maxStudents(char[][] seats) {
        int m = seats.length;
        int n = seats[0].length;

        int[] broken = new int[m];

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (seats[r][c] == '#') {
                    broken[r] |= 1 << c;
                }
            }
        }

        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int r = 0; r < m; r++) {
            int[] nextDp = new int[1 << n];
            Arrays.fill(nextDp, -1);

            for (int curr = 0; curr < (1 << n); curr++) {
                if ((curr & broken[r]) != 0)
                    continue;

                if ((curr & (curr >> 1)) != 0)
                    continue;

                int students = Integer.bitCount(curr);

                for (int prev = 0; prev < (1 << n); prev++) {
                    if (dp[prev] == -1)
                        continue;

                    if ((curr & (prev >> 1)) != 0)
                        continue;

                    if ((curr & (prev << 1)) != 0)
                        continue;

                    nextDp[curr] = Math.max(
                        nextDp[curr],
                        dp[prev] + students
                    );
                }
            }

            dp = nextDp;
        }

        int answer = 0;

        for (int value : dp) {
            answer = Math.max(answer, value);
        }

        return answer;
    }
}