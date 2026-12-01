class Solution {
    public String mergeAlternately(String word1, String word2) {
        int l1=word1.length();
        int l2=word2.length();
        String ans="";
        int p1=0,p2=0;
        
        while(p1<l1 && p2<l2){
            ans=ans+word1.charAt(p1);
            ans=ans+word2.charAt(p1);
            p1++;p2++;

        }
        while(p1<l1){
            ans=ans+word1.charAt(p1);
            p1++;
        }
         while(p2<l2){
            ans=ans+word2.charAt(p2);
            p2++;
        }
       
        return ans;
    }
}