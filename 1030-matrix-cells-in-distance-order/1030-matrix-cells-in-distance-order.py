class Solution(object):
    def allCellsDistOrder(self, rows, cols, rCenter, cCenter):
        """
        :type rows: int
        :type cols: int
        :type rCenter: int
        :type cCenter: int
        :rtype: List[List[int]]
        """
        ans = []

        # Step 1: Iterate through every cell in the grid
        for row in range(rows):
            for col in range(cols):
                # Step 2: Calculate Manhattan Distance
                dist = abs(rCenter - row) + abs(cCenter - col)
                # Store distance first to make sorting easier
                ans.append([dist, row, col])

        # Step 3: Sort by distance (first element of sublist)
        ans.sort()
        
        # Step 4: Extract only the coordinates for the final result
        result = [[row, col] for dist, row, col in ans]

        return result
        