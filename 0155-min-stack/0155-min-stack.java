class MinStack {
    Stack<Integer> st;
    Stack<Integer> temp;
    public MinStack() {
        st = new Stack<>();
        temp = new Stack<>();
    }
    
    public void push(int val) {
        st.push(val);
        if(temp.isEmpty() || val <= temp.peek()){
            temp.push(val);
        }
    }
    
    public void pop() {
        if(st.isEmpty() || temp.isEmpty()) return;
        if(st.peek().equals(temp.peek()))
        temp.pop();
        st.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        if(temp.isEmpty())
        return -1;

        return temp.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(val);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */