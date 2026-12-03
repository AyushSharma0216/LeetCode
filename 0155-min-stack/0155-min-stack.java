class MinStack {
    Deque<Integer> st = new ArrayDeque<>();
    Deque<Integer> minst = new ArrayDeque<>();
    
    public MinStack() {
        
    }
    
    public void push(int value) {
        st.push(value);
        if(minst.isEmpty() || minst.peek()>=value){
            minst.push(value);
        }
    }
    
    public void pop() {
        int record = st.pop();
        if(minst.peek().equals(record)){
            minst.pop();
        }
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minst.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */