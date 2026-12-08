class Solution {
    public int characterReplacement(String s, int k) {
        //check striver
        //suppose we have str=AABAB here len=5 max freq(A)=3 therefore we can do atmost 2 changes
        //i.e both B to A......***chnages=len - maxfreq***

        // int l = s.length();
        // int ans=0;

        // for(int i=0;i<l;i++){
        //     int[] hash = new int[26];
        //     int max_freq=0;
        //     for(int j=i;j<l;j++){
        //         hash[s.charAt(j)-'A']++;
        //         max_freq=Math.max(max_freq,hash[s.charAt(j)-'A']);

        //         int changes = (j-i+1)-max_freq;
        //         if(changes<=k){
        //             ans=Math.max(ans,j-i+1);
        //         }
        //         else break;
        //     }
        // }
        // return ans;
         
         //optimal
        int n=s.length();
        Map<Character,Integer> map = new HashMap<>();
        int l=0,r=0;
        int max=0;
        int changes=0;
        while(r<n){

           map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
           int max_freq = Collections.max(map.values());
           changes = (r-l+1)-max_freq;

           while(changes>k){
            map.put(s.charAt(l),map.get(s.charAt(l))-1);
            if(map.get(s.charAt(l)) == 0) map.remove(s.charAt(l));
            l++;

            max_freq = Collections.max(map.values());
            changes = (r-l+1)-max_freq;
           }

           max=Math.max(max,r-l+1);
           r++;
        }
        return max;
    }
}
