public class Stack {
    int size;
    int arr[];
    int idx;

    public Stack(int size) {
        this.size = size;
        arr = new int[size];
        idx = -1;
    }

    public void push(int x) {
        if (idx == size - 1) {
            throw new RuntimeException("Stack is overflow");
        }
        idx++;
        arr[idx] = x;
    }

    public void pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is Empty");
        }

        arr[idx] = 0;
        idx--;
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is Empty");
        }
        return arr[idx];
    }

    public boolean isEmpty() {
        return idx == -1;
    }

    public void print() {
        if (!isEmpty()) {
            for (int i = 0; i <= idx; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
    }

    public int getSize() {
        return idx + 1;
    }
}
