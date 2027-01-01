public class myQueue {
    private Node head;
    private Node tail;

    public myQueue() {
        head = null;
        tail = null;
    }

    public boolean isEmpty() {
        return head == null && tail == null;
    }

    public void enqueue(int x) {
        Node newNode = new Node(x);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    public void dequeue() {
        if (isEmpty()) {
            return;
        }

        head = head.next;
        if (head == null) {
            tail = null;
        }
    }

    public int getFront() {
        if (isEmpty()) {
            return -1;
        }

        int val = head.data;
        return val;
    }

    public int size() {
        int size = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            size++;
        }
        return size;
    }
}
