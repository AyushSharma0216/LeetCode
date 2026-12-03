
class Solution {
    public String removeOuterParentheses(String s) {

        Deque<Character> st = new ArrayDeque<>();
        StringBuilder result = new StringBuilder();

        for(char ch : s.toCharArray()) {

            if(ch == '(') {

                if(!st.isEmpty()) {
                    result.append(ch);
                }

                st.push(ch);
            }
            else {

                st.pop();

                if(!st.isEmpty()) {
                    result.append(ch);
                }
            }
        }

        return result.toString();
    }
}
