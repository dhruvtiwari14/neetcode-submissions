class Solution {
    public boolean isPalindrome(String s) {
        
        s = s.replace(" ", "");
        s = s.replaceAll("[^a-zA-Z0-9]", "");
        s=s.toLowerCase();
        int l=s.length();
        int p1=0,p2=l-1;
        boolean ans=true;
        while(p1<=p2){
            if(s.charAt(p1)==s.charAt(p2)){
                p1++;p2--;
                ans=true;
            }
            else return false;   
        }
        return ans;

    }
}
