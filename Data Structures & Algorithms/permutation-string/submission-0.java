class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int l1=s1.length();
        int l2=s2.length();

        char[] arr1 = s1.toCharArray();
        char[] arr2 = s2.toCharArray();

        Arrays.sort(arr1);

        for(int i=0;i<=l2-l1;i++){
            char[] arr = new char[l1];
            int z=0;
            for(int j=i;j<i+l1;j++){
                arr[z++]=arr2[j];
            }
            Arrays.sort(arr);
            if(Arrays.equals(arr,arr1)) return true;
        }
        return false;

    }
}
