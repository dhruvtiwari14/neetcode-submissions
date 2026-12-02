class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        int max=0;
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }

        for(int i=0;i<n;i++){
            int ele=nums[i];
            int c=0;
            if(map.containsKey(nums[i]-1)) continue;
            while(map.containsKey(ele)){
                ele++;
                c++;
            }
            max=Math.max(max,c);
        }
        return max;
    }
    // public boolean ls(int[] arr,int x){
    //     for(int i=0;i<arr.length;i++){
    //         if(arr[i]==x) return true;
    //     }
    //     return false;
    // }
}
