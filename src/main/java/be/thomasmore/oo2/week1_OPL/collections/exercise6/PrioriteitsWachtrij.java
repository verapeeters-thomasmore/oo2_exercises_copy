package be.thomasmore.oo2.week1_OPL.collections.exercise6;

import java.util.PriorityQueue;
import java.util.Queue;

//een alternatieve oplossing van dezelfde oefening vind je in test week1_OPL/collections/QueueTest.java
public class PrioriteitsWachtrij {
    public static void main(String[] args) {
        System.out.println("Priority Queue met natuurlijke volgorde: ");
        Queue<String> queue = makeQueue();
        System.out.println(queue);

        handleAllElementsInQueue(queue);

        System.out.println("Priority Queue met Comparator: ");
        Queue<String> queueWithComparator = makeQueueWithComparator();
        System.out.println(queueWithComparator);
        handleAllElementsInQueue(queueWithComparator);


    }

    private static void handleAllElementsInQueue(Queue<String> queue) {
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
        System.out.println(queue);
    }

    private static Queue<String> makeQueue() {
        PriorityQueue<String> queue = new PriorityQueue<>();
        queue.add("paard");
        queue.add("Motor");
        queue.add("Aardbei");
        queue.add("gitaar");
        queue.add("abc");
        return queue;
    }

    private static Queue<String> makeQueueWithComparator() {
        PriorityQueue<String> queue = new PriorityQueue<>(String.CASE_INSENSITIVE_ORDER);
        queue.add("paard");
        queue.add("Motor");
        queue.add("Aardbei");
        queue.add("gitaar");
        queue.add("abc");
        return queue;
    }


}
