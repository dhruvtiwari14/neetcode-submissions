class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        int n=nums.length;
        if(n<=1) return false;
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<=k;i++){
            if(set.contains(nums[i])) return true;
            set.add(nums[i]);
        }
        for(int i=k+1;i<n;i++){
            set.remove(nums[i-(k+1)]);
            if(set.contains(nums[i])) return true;
            set.add(nums[i]);
        }
 
        return false;
        }
    }
