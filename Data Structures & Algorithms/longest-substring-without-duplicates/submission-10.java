class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=s.length();
        int left=0;
        int max=0;
        int r=0;
        Set<Character> set = new HashSet<>();
        while(r<l){
           while(set.contains(s.charAt(r))){
            set.remove(s.charAt(left));//******************
            left++;
           }
           set.add(s.charAt(r));
           r++;
           max=Math.max(max,set.size());
        }
        return max;
    }
}
