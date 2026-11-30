#include <iostream>
#include <string>
#include <unordered_set>
#include <algorithm> 

class Solution {
public:
    int lengthOfLongestSubstring(std::string s) {
        int n = s.length();
        if (n == 0) {
            return 0;
        }

        std::unordered_set<char> charSet;
        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < n; ++right) {
            while (charSet.count(s[right])) {
                charSet.erase(s[left]);
                left++;
            }
            charSet.insert(s[right]);
            maxLength = std::max(maxLength, right - left + 1);
        }
        return maxLength;
    }
};


    