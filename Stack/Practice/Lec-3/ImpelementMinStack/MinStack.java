import java.util.ArrayList;
import java.util.List;

public class MinStack {
    List<Pair> st;
    public MinStack() {
        st = new ArrayList<>();
    }
    
    public void push(int value) {
        if (st.isEmpty()) {
            Pair p = new Pair();
            p.first = value;
            p.second = value;
            st.add(p);
        } else {
            Pair p = new Pair();
            p.first = value;
            p.second = Math.min(value, st.getLast().second);
            st.add(p);
        }
    }
    
    public void pop() {
        st.removeLast();
    }
    
    public int top() {
        return st.getLast().first;
    }
    
    public int getMin() {
        return st.getLast().second;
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