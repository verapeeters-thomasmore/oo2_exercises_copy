package be.thomasmore.oo2.week1_OPL.collections;

import org.junit.jupiter.api.Test;

import java.util.Stack;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

//exercise 7 and 8
public class StackTest {
    boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();
        for (char c : expression.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) {
                    return false;
                } else {
                    char top = stack.pop();
                    if ((c == ')' && top != '(') ||
                        (c == '}' && top != '{') ||
                        (c == ']' && top != '[')) {
                        return false;
                    }
                }
            }
        }

        return stack.isEmpty();
    }

    @Test
    void isBalanced_ExpressionIsBalanced_returnsTrue() {
        assertTrue(isBalanced("()[]{}"));
        assertTrue(isBalanced("([])"));
        assertTrue(isBalanced("ab[{cde(def[gh*ij]klm)nop}q]r"));
    }

    @Test
    void isBalanced_ExpressionIsNotBalanced_returnsFalse() {
        assertFalse(isBalanced("()[]{}("));
        assertFalse(isBalanced("{[(])"));
        assertFalse(isBalanced("((("));
    }
}
