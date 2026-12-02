class Solution {
    public int maxArea(int[] heights) {
        int n=heights.length;
        int l=0,r=n-1;
        int ans=0;
        while(l<r){
            int height = Math.min(heights[l],heights[r]);
            int water = (r-l)*height;
            ans=Math.max(water,ans);
            if(heights[l]>heights[r]) r--;
            else l++;
        }
        return ans;
        }
    }

