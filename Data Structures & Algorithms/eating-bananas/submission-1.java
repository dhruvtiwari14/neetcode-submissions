class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n=piles.length;
        int max=0;
       
        for(int i=0;i<n;i++){
            max=Math.max(max,piles[i]);
        }
        int low=1,high=max;
        int ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;

            long timetaken = func(piles,mid);
            if(timetaken<=h){
                ans=mid;
                high=mid-1;
            }
            else low=mid+1;
        }
        return ans;
        
    }
    long func(int[] arr,int mid){
        long total=0;
        for(int i=0;i<arr.length;i++){
            total+=(int) Math.ceil((double)arr[i]/mid);
        }
        return total;
    }
}
