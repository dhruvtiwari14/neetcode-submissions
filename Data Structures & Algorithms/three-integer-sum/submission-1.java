class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n=nums.length;

        for(int i=0;i<n;i++){
          Set<Integer> set = new HashSet<>();
          for(int j=i+1;j<n;j++){
            int k=0-(nums[i]+nums[j]);
            if(set.contains(k)){
                List<Integer> temp = new ArrayList<>();
                temp.add(nums[i]);
                temp.add(nums[j]);
                temp.add(k);
                Collections.sort(temp);
                if(ans.contains(temp)) continue;
                ans.add(temp);
            }
            set.add(nums[j]);
          }
        }
        return ans;
    }
}
