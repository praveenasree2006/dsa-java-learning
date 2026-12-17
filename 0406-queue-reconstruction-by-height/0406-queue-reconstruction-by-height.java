class Solution {
    static int compare(int[] a, int[] b) {
        if (a[0] == b[0]) return Integer.compare(a[1], b[1]);
        return Integer.compare(b[0], a[0]);
    }

    public int[][] reconstructQueue(int[][] people) {
        int n = people.length;

        Arrays.sort(people, Solution::compare);
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            int idx = people[i][1];
            res.add(idx, people[i]);
        }

        return res.toArray(new int[n][]);
    }
}