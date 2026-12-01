class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int c=0;
        int ele=0;
        for(int i=0;i<n;i++){
            if(c==0){
             ele = nums[i];
             c=1;
            }
            else if(nums[i]==ele) c++;
            else c--;
        }
         int count=0;
            for(int i=0;i<n;i++){
                if(nums[i]==ele){
                    count++;
                }
            }
            if(count>(n/2)) 
            return ele;

            return 0;
    }
}
