package be.thomasmore.oo2.week1_OPL.collections.exercise5;

import java.util.LinkedList;
import java.util.Queue;

//een alternatieve oplossing van dezelfde oefening vind je in test week1_OPL/collections/QueueTest.java
public class SimpleQueue {
    public static void main(String[] args) {
        Queue<String> klantenrij = new LinkedList<>();
        klantenrij.offer("Klant A");
        klantenrij.offer("Klant B");
        klantenrij.offer("Klant C");
        System.out.println(klantenrij);

        System.out.println(klantenrij.poll());
        System.out.println(klantenrij);

        System.out.println(klantenrij.peek());
        System.out.println(klantenrij);
    }
}
