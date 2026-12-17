class Solution {
    public int heightChecker(int[] heights) {
        int count=0,n=heights.length;
        int duplicate[]=new int[n];
        for(int i=0;i<n;i++)
        {
            duplicate[i]=heights[i];
        }
        Arrays.sort(heights);
        for(int i=0;i<n;i++)
        {
            if(duplicate[i]!=heights[i])
            {
                count++;
            }
        }
        return count;
    }
}