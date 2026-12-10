import java.util.Arrays;

public class Stack {
    public int arr[];
    public int size;
    public int top1;
    public int top2;

    public Stack(int size) {
        arr = new int[size];
        this.size = size;
        this.top1 = -1;
        this.top2 = size;
        Arrays.fill(arr, -1);
    }

    public void push1(int data) {
        if (top2 - top1 == 1) {
            System.out.print("OVERFLOW");
            return;
        }

        top1++;
        arr[top1] = data;
    }

    public void push2(int data) {
        if (top2 - top1 == 1) {
            System.out.print("OVERFLOW");
            return;
        }

        top2--;
        arr[top2] = data;
    }

    public void pop1() {
        if (top1 == -1) {
            System.out.print("UNDERFLOW");
            return;
        }

        arr[top1] = -1;
        top1--;
    }

    public void pop2() {
        if (top2 == size) {
            System.out.print("UDERFLOW");
            return;
        }

        arr[top2] = -1;
        top2++;
    }

    public void print() {
        System.out.println("Top1: " + top1);
        System.out.println("Top2: " + top2);
        System.out.print("Stack: [");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("]");
    }
}
