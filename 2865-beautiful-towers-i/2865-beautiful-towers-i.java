class Solution {
    public long maximumSumOfHeights(int[] heights) {
        int n = heights.length;
        long sum = 0,maxi=0;
        for(int h : heights)sum+=h;
        
        for(int i=0;i<n;i++)
        {
            long h1 = 0;
            int cur=heights[i];
            for(int j=i-1;j>=0;j--)
            {
                if(heights[j]>cur) h1+=heights[j]-cur;
                else cur = heights[j];
            }
            cur = heights[i];
            for(int j=i+1;j<n;j++)
            {
                if(heights[j]>cur) h1+=heights[j]-cur;
                else cur = heights[j];
            }
            maxi=Math.max(maxi,sum-h1);
        }
        return maxi;
    }
}