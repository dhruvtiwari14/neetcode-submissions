class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        
        Stack<Integer> st = new Stack<>();
        int max=0;
        int nse=n,pse=-1;
        for(int i=0;i<n;i++){
            while(!st.isEmpty() && heights[st.peek()] > heights[i]){
                int ele = heights[st.pop()];
                nse = i;
                pse = st.isEmpty()?-1:st.peek();
                int area = ele*(nse-pse-1);
                max=Math.max(max,area);
            }
            st.push(i);
        }
        while(!st.isEmpty()){//no nse 
           nse = n;
           int ele=heights[st.pop()];
           pse=st.isEmpty()?-1:st.peek();
           int area = ele*(nse-pse-1);
           max=Math.max(max,area);
        }
        return max;

        
    }
}
