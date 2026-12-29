public class MyCircularQueue {
    public int arr[];
    public int size;
    public int front;
    public int rear;

    public MyCircularQueue(int size) {
        arr = new int[size];
        this.size = size;
        front = -1;
        rear = -1;
    }

    public boolean enQueue(int val) {
        // overflow
        // emptyCase
        // circular nature
        // normal flow
        if ((front == 0 && rear == size - 1) || (rear == (front - 1))) {
            return false;
        } else if (isEmpty()) {
            front++;
            rear++;
            arr[rear] = val;
            return true;
        } else if (rear == size - 1 && front != 0) {
            rear = 0;
            arr[rear] = val;
            return true;
        } else {
            rear++;
            arr[rear] = val;
            return true;
        }
    }

    public boolean deQueue() {
        // underflow
        // singleElement
        // circular nature
        // normal flow
        if (isEmpty()) {
            return false;
        } else if (front == rear) {
            arr[front] = -1;
            front = -1;
            rear = -1;
            return true;
        } else if (front == size - 1) {
            arr[front] = -1;
            front = 0;
            return true;
        } else {
            arr[front] = -1;
            front++;
            return true;
        }
    }

    public boolean isEmpty() {
        return front == -1 && rear == -1;
    }

    public int Front() {
        if (isEmpty()) {
            return -1;
        }

        return arr[front];
    }

    public int Rear() {
        if (isEmpty()) {
            return -1;
        }
        return arr[rear];
    }

    public boolean isFull() {
        return (front == 0 && rear == (size - 1)) || ((front - 1) == rear);
    }

    public int size() {
        if (isEmpty()) {
            return 0;
        } else {
            return (rear - front + 1);
        }
    }

    public void print() {
        System.out.println("Printing Queue");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}