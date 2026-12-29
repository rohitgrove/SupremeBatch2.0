import java.util.LinkedList;
import java.util.Queue;

public class BasicsOfQueue {
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(5);
        System.out.println("Size Of Queue: " + q.size());

        if (q.isEmpty()) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Queue is not empty");
        }

        q.poll();
        q.offer(10);
        q.offer(20);
        q.offer(30);

        System.out.println("Front element of queue: " + q.peek());
    }
}
