class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n=nums.length;
        int l=0,r=-1;
        int sum=0;
        int ans=Integer.MAX_VALUE;
        while(r<n){
            while(l<=r && sum>=target){
                ans=Math.min(ans,r-l+1);
                sum-=nums[l];
                l++;
            }
            
            r++;
            if(r<n){
            sum+=nums[r];
            }
        

        }
        if(ans == Integer.MAX_VALUE) ans = 0;
        return ans;
    }
}