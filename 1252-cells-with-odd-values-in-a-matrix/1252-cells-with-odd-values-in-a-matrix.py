class Solution:
    def oddCells(self, m: int, n: int, indices: list[list[int]]) -> int:
        x,y=[0]*n,[0]*m
        count=0
        for i,j in indices:
            y[i]+=1
            x[j]+=1
        for k in y:
            for l in x:
                count+=(k+l)%2
        return count