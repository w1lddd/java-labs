package edu.course.lab04;

import java.util.HashMap;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MutableKeyTest {
    private static class MutableKey {
        private int number;

        MutableKey(int number) {
            this.number = number;
        }

        @Override
        public boolean equals(Object other) {
            return other instanceof MutableKey key && number == key.number;
        }

        @Override
        public int hashCode() {
            return number;
        }
    }

    @Test
    void changingKeyCanBreakLookup() {
        HashMap<MutableKey, String> samples = new HashMap<>();
        MutableKey key = new MutableKey(1);
        samples.put(key, "cat");
        assertEquals("cat", samples.get(key));

        key.number = 2;

        assertNull(samples.get(key));
        assertEquals(1, samples.size());
        assertTrue(samples.containsValue("cat"));

        key.number = 1;
        assertEquals("cat", samples.get(key));
    }
}
