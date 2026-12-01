class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            int x=nums[i];
            int c=0;
            for(int j=0;j<n;j++){
                if(nums[j]==x){
                    c++;
                }
            }
            
            if(c>(n/3)){
                if(list.contains(x)) continue;
              else list.add(x);
              if(list.size()==2) break;
            }
        }
        return list; 
    }
}