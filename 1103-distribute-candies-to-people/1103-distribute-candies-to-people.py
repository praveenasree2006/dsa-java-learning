import math
from typing import List
import numpy as np

class Solution:
    def distributeCandies(self, candies: int, num_people: int) -> list[int]:
        k = (math.isqrt(1 + 8 * candies) - 1) // 2
        remainder = candies - k * (k + 1) // 2
        q, r = divmod(k, num_people)

        idx = np.arange(1, num_people + 1, dtype=np.int64)
        ans = q * idx + num_people * q * (q - 1) // 2

        if r > 0:
            ans[:r] += q * num_people + idx[:r]
        if remainder > 0:
            ans[r] += remainder

        return ans.tolist()        