class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        for (int l = 0; l < nums.length; l++) {
            int lo = nums[l], hi = nums[l];
            for (int r = l + 1; r < nums.length; r++) {
                lo = Math.min(lo, nums[r]);
                hi = Math.max(hi, nums[r]);
                ans += (long) hi - lo;
            }
        }
        return ans;
    }
}