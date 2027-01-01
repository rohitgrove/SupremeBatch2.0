public class Main {
    public static void main(String[] args) {
        myQueue q = new myQueue();

        q.enqueue(5);
        q.enqueue(3);
        q.enqueue(4);
        System.out.println(q.getFront()); // 5
        q.dequeue();
        System.out.println(q.size());     // 2
        System.out.println(q.isEmpty());  // false
    }
}
