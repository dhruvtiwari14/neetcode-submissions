class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        int l=1;
        if(n==0) return 0;
        for(int i=0;i<n;i++){
            int x=nums[i];
            int c=1;
            while(ls(nums,x+1)==true){
                x++;
                c++;
            }
           l=Math.max(l,c);
        }
        return l;
    }
    public boolean ls(int arr[],int n){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==n) return true;
        }
        return false;
    }
}
