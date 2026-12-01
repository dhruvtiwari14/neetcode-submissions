class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n=nums.length;
        int[] ans = new int[2];
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
          int k=target-nums[i];

          if(map.containsKey(k)){
            return new int[]{map.get(k), i};
          }
          map.put(nums[i],i);
        }
        return new int[0];
    }
}
