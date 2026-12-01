class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] ans = new int[n];
        int z=0;
        for(int i=0;i<n;i++){
            int temp=temperatures[i];
            int c=0;
            int j=i;
            while(j<n && temperatures[j]<=temp){
                c++;
                j++;
            }
            if(j==n) ans[z++]=0;
            else ans[z++]=c;
        }
        return ans;
    }
}
