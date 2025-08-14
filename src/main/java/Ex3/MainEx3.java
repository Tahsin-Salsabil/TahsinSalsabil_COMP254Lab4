package Ex3;

import Files.LinkedQueue;

public class MainEx3 {
    public static void main(String[] args) {
        LinkedQueue<Integer> q1 = new LinkedQueue<>();
        q1.enqueue(1); q1.enqueue(2); q1.enqueue(3);

        LinkedQueue<Integer> q2 = new LinkedQueue<>();
        q2.enqueue(4); q2.enqueue(5);

        q1.concatenate(q2);

        System.out.println("Is q2 empty? " + q2.isEmpty());
        System.out.print("q1 after concatenation: ");
        while (!q1.isEmpty()) System.out.print(q1.dequeue() + " ");
        System.out.println();

        LinkedQueue<Integer> queue1 = new LinkedQueue<>();
        LinkedQueue<Integer> queue2 = new LinkedQueue<>();
        queue2.enqueue(5);
        queue1.concatenate(queue2);
        System.out.println("queue1 dequeues: " + queue1.dequeue());
        System.out.println("Is queue2 now empty? " + queue2.isEmpty());
    }
}
