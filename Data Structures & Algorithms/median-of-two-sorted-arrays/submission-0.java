class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
        int[] arr = new int[n1+n2];
        int z=0;
        for(int i=0;i<n1;i++){
            arr[z++]=nums1[i];
        }
        for(int j=0;j<n2;j++){
            arr[z++]=nums2[j];
        }
        Arrays.sort(arr);
        int len=arr.length;
        if(len%2 == 0){
           double mid1=arr[len/2];
           double mid2=arr[(len/2)-1];
           return (mid1+mid2)/2.0;
        }
        else return arr[len/2];
    }
}
