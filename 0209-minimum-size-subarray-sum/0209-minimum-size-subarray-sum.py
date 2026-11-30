class Solution(object):
    def minSubArrayLen(self, target, nums):
        """
        :type target: int
        :type nums: List[int]
        :rtype: int
        """
        n = len(nums)

        minSize = float('inf')
        total = 0
        left = 0

        for right in range(n):
            total += nums[right]

            while total >= target:
                minSize = min(minSize, right - left + 1)

                total -= nums[left]
                left += 1

        return 0 if minSize == float('inf') else minSize
        