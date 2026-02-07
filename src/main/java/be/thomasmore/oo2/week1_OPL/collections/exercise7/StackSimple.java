package be.thomasmore.oo2.week1_OPL.collections.exercise7;

import java.util.Stack;

//een alternatieve oplossing van dezelfde oefening vind je in test week1_OPL/collections/StackTest.java
public class StackSimple {
    public static void main(String[] args) {
        Stack<String> boekenStapel = new Stack<>();
        boekenStapel.push("boek 1");
        boekenStapel.push("boek 2");
        boekenStapel.push("boek 3");
        System.out.println(boekenStapel);

        System.out.println(boekenStapel.pop());
        System.out.println(boekenStapel);

        System.out.println(boekenStapel.peek());
        System.out.println(boekenStapel);
    }
}
