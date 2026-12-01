class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=s.length();
        if(l<=1) return l;
        int max=Integer.MIN_VALUE;
        Set<Character> set = new HashSet<>();
        int left=0;
        for(int i=0;i<l;i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(left));
                left++;
              
            } 
            set.add(s.charAt(i));
            max=Math.max(max,set.size());
        }
        return max;
    }
}
