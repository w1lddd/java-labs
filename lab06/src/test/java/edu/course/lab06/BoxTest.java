package edu.course.lab06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BoxTest {
    @Test
    void storesAndReplacesText() {
        Box<String> box = new Box<>("cat");
        assertEquals("cat", box.get());
        box.set("dog");
        assertEquals("dog", box.get());
        // box.set(42);
    }

    @Test
    void storesAndReplacesInteger() {
        Box<Integer> box = new Box<>(128);
        assertEquals(128, box.get());
        box.set(64);
        assertEquals(64, box.get());
    }
}
