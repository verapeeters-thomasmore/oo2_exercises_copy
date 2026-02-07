package be.thomasmore.oo2.week1_OPL.collections.exercise8;

import java.util.Stack;

//een alternatieve oplossing van dezelfde oefening vind je in test week1_OPL/collections/StackTest.java
public class HaakjesValidatie {
    public static void main(String[] args) {
        HaakjesValidatie haakjesValidatie = new HaakjesValidatie();
        System.out.println(haakjesValidatie.isBalanced("()")); //true
        System.out.println(haakjesValidatie.isBalanced("(")); //false
        System.out.println(haakjesValidatie.isBalanced("[()]")); //true
        System.out.println(haakjesValidatie.isBalanced("[(]")); //false
        System.out.println(haakjesValidatie.isBalanced("[{}]")); //true
        System.out.println(haakjesValidatie.isBalanced("(geldig)")); //true
        System.out.println(haakjesValidatie.isBalanced("[niet geldig")); //false
        System.out.println(haakjesValidatie.isBalanced("{{))")); //false
        System.out.println(haakjesValidatie.isBalanced("{{{")); //false
    }

    private boolean isBalanced(String s) {
        System.out.println("checking " + s + " ...");
        Stack<Character> stack = new Stack<>();
        String openHaakjes = "([{";
        String sluitendeHaakjes = ")]}";
        boolean ok = true;
        for (int i = 0; ok && i < s.length(); i++) {
            char c = s.charAt(i);
            if (openHaakjes.indexOf(c) >= 0) {
                stack.push(c);
            } else {
                int indexSluitendHaakje = sluitendeHaakjes.indexOf(c);
                if (indexSluitendHaakje >= 0) {
                    if (stack.pop() != openHaakjes.charAt(indexSluitendHaakje))
                        ok = false;
                }
            }
        }
        return stack.isEmpty();
    }
}
