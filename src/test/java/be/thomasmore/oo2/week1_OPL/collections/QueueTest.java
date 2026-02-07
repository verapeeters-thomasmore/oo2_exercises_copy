package be.thomasmore.oo2.week1_OPL.collections;

import org.junit.jupiter.api.Test;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

import static org.junit.jupiter.api.Assertions.assertEquals;

//exercise 5 and 6
public class QueueTest {
    @Test
    void queueSimple() {
        Queue<String> queue = new LinkedList<>();
        queue.offer("Klant A");
        queue.offer("Klant B");
        queue.offer("Klant C");

        System.out.println(queue);

        System.out.println(queue.poll());
        System.out.println(queue.peek());

        assertEquals("Klant B", queue.peek(), "The peek should be the first element in the queue");
    }

    PriorityQueue<String> makeQueue(Comparator<String> comparator) {
        PriorityQueue<String> queue;
        if (comparator != null) {
            queue = new PriorityQueue<>(comparator);
        }
        else {
            queue = new PriorityQueue<>();
        }
        queue.offer("paard");
        queue.offer("Motor");
        queue.offer("Aardbei");
        queue.offer("gitaar");
        queue.offer("abc");

        return queue;
    }

    @Test
    void queueAdvanced() {
        PriorityQueue<String> queue = makeQueue(null);
        System.out.println("Zonder comparator:");
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }

        System.out.println("Met comparator:");
        queue = makeQueue(String.CASE_INSENSITIVE_ORDER);
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }
    }
}
