class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n=nums.length;
        int[] ans = new int[n];
        int z=0;
       
        for(int i=0;i<n;i++){
             int mul=1;
            for(int j=0;j<n;j++){
                if(i==j) continue;
                mul*=nums[j];
            }
            ans[z++]=mul;
        }
        return ans;
    }
}  
