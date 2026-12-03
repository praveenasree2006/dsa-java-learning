#include <vector>

class Solution {
public:
    std::vector<std::vector<int>> generate(int numRows) {
        std::vector<std::vector<int>> pascalTriangle;

        if (numRows == 0) {
            return pascalTriangle;
        }

    
        pascalTriangle.push_back({1});

    
        for (int i = 1; i < numRows; ++i) {
            std::vector<int> currentRow;
            currentRow.push_back(1); 
            for (int j = 1; j < i; ++j) {
                currentRow.push_back(pascalTriangle[i - 1][j - 1] + pascalTriangle[i - 1][j]);
            }

            currentRow.push_back(1); 
            pascalTriangle.push_back(currentRow);
        }

        return pascalTriangle;
    }
};