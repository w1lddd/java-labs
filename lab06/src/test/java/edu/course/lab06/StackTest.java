package edu.course.lab06;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StackTest {
    @Test
    void startsEmpty() {
        Stack<String> stack = new Stack<>();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void removesStringsInReverseInsertionOrder() {
        Stack<String> stack = new Stack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");
        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void supportsIntegersAndPeekDoesNotRemove() {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        assertFalse(stack.isEmpty());
        assertEquals(20, stack.peek());
        assertEquals(2, stack.size());
        assertEquals(20, stack.pop());
        assertEquals(10, stack.peek());
        assertEquals(1, stack.size());
    }

    @Test
    void rejectsNullWithoutChangingStack() {
        Stack<String> stack = new Stack<>();
        stack.push("A");
        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
        assertEquals(1, stack.size());
        assertEquals("A", stack.peek());
    }

    @Test
    void rejectsPopAndPeekOnEmptyStack() {
        Stack<String> stack = new Stack<>();
        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void canBeReusedAfterLastElementIsRemoved() {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        assertEquals(10, stack.pop());
        assertThrows(NoSuchElementException.class, stack::peek);
        stack.push(20);
        assertEquals(20, stack.pop());
        assertTrue(stack.isEmpty());
    }
}
