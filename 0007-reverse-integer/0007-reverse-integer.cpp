#include <iostream>
#include <limits> // Required for std::numeric_limits

class Solution {
public:
    int reverse(int x) {
        long long reversed = 0; // Use long long to handle potential overflow during reversal
        while (x != 0) {
            int digit = x % 10;
            reversed = reversed * 10 + digit;
            // Check for overflow before casting back to int
            if (reversed > std::numeric_limits<int>::max() || reversed < std::numeric_limits<int>::min()) {
                return 0;
            }
            x /= 10;
        }
        return static_cast<int>(reversed);
    }
};

