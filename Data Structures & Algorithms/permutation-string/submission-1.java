class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int l1=s1.length();
        int l2=s2.length();

        int[] arr1 = new int[26];
        for(int i=0;i<l1;i++){
            arr1[s1.charAt(i)-'a']++;
        }
        
        for(int i=0;i<=l2-l1;i++){
            int[] arr = new int[26];
            int z=0;
            for(int j=i;j<i+l1;j++){
                arr[s2.charAt(j)-'a']++;
            }
            if(Arrays.equals(arr,arr1)) return true;
        }
        return false;

    }
}
