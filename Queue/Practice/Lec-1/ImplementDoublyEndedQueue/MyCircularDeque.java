import java.util.Arrays;

class MyCircularDeque {

    private int arr[];
    private int size;
    private int front;
    private int rear;

    public MyCircularDeque(int size) {
        arr = new int[size];
        Arrays.fill(arr, -1);
        this.size = size;
        front = -1;
        rear = -1;
    }

    public boolean insertLast(int val) {
        if (isFull()) {
            return false;
        } else if (isEmpty()) {
            front = rear = 0;
        } else if (rear == size - 1) {
            rear = 0;
        } else {
            rear++;
        }

        arr[rear] = val;
        return true;
    }

    public boolean insertFront(int val) {
        if (isFull()) {
            return false;
        } else if (isEmpty()) {
            front = rear = 0;
        } else if (front == 0) {
            front = size - 1;
        } else {
            front--;
        }

        arr[front] = val;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) {
            return false;
        }

        arr[front] = -1;

        if (front == rear) {
            front = rear = -1;
        } else if (front == size - 1) {
            front = 0;
        } else {
            front++;
        }

        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) {
            return false;
        }

        arr[rear] = -1;

        if (front == rear) {
            front = rear = -1;
        } else if (rear == 0) {
            rear = size - 1;
        } else {
            rear--;
        }

        return true;
    }

    public int getFront() {
        if (isEmpty()) {
            return -1;
        }

        return arr[front];
    }

    public int getRear() {
        if (isEmpty()) {
            return -1;
        }

        return arr[rear];
    }

    public boolean isEmpty() {
        return front == -1 && rear == -1;
    }

    public boolean isFull() {
        return (front == 0 && rear == size - 1) ||
                (front == rear + 1);
    }
}
