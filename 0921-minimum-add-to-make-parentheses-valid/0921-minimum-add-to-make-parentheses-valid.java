class Solution {
    public int minAddToMakeValid(String s) {
        Deque<Character> st = new ArrayDeque<>();
        int count=0;
        for(char ch : s.toCharArray()){
            if (ch == '(' || st.isEmpty()) {
                st.push(ch);
            } else {
                if(st.peek()=='('){
                    st.pop();
                }
                else{
                    st.push(ch);
                }
            }
            
        }
        while(!st.isEmpty()){
            st.pop();
            count++;
        }
        return count;
    }
}