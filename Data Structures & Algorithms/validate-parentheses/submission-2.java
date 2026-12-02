class Solution {
    public boolean isValid(String s) {
        int l=s.length();
        Stack<Character> st = new Stack<>();

        for(int i=0;i<l;i++){
            char x = s.charAt(i);
            if(x=='(' || x=='{' || x=='['){
                st.push(x);
            }
            else{
                if(st.isEmpty()) return false;

                char top = st.pop();
                if((x==')' && top!='(') || (x=='}' && top!='{') || (x==']' && top!='[')){
                    return false;
                }
            }
        }
        return st.isEmpty();
    }
}
