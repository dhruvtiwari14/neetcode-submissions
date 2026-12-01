class MinStack {

        Stack<Long> st  = new Stack<>();
        long min;
    public MinStack() {
    }
    
    public void push(int val) {
        if(st.isEmpty()){
            st.push((long)val);
            min=val;
        }
        else if(val>=min) st.push((long)val);
        else{
            st.push((2L*val)-min);
            min=val;
        }
    }
    
    public void pop() {
        if(st.isEmpty()) return;
        long x=st.peek();
        st.pop();
        if(x<min){
            min=(2*min)-x;
        }
    }
    
    public int top() {
        long x=st.peek();
        if(min<=x)return (int)x;
        return (int)min;
    }
    
    public int getMin() {
        return (int)min;
    }
}
