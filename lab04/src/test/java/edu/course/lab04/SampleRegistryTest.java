package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SampleRegistryTest {
    private final SampleRegistry registry = new SampleRegistry();

    @Test
    void findsSampleByEqualKey() {
        SampleId first = new SampleId("images", 7);
        SampleId second = new SampleId("images", 7);
        DataSample sample = new DataSample("cat");

        registry.put(first, sample);

        assertNotSame(first, second);
        assertEquals(first, second);
        assertEquals(second, first);
        assertEquals(first.hashCode(), second.hashCode());
        assertTrue(registry.containsKey(second));
        assertSame(sample, registry.get(second));
    }

    @Test
    void bothDatasetNameAndNumberMatter() {
        SampleId id = new SampleId("images", 7);

        assertNotEquals(id, new SampleId("images", 8));
        assertNotEquals(id, new SampleId("videos", 7));
    }

    @Test
    void rejectsNullAndAnotherTypeInEquals() {
        SampleId id = new SampleId("images", 7);

        assertFalse(id.equals(null));
        assertFalse(id.equals("images"));
    }

    @Test
    void equalKeyReplacesValueWithoutIncreasingSize() {
        SampleId id = new SampleId("images", 7);
        DataSample replacement = new DataSample("dog");
        registry.put(id, new DataSample("cat"));

        registry.put(new SampleId("images", 7), replacement);

        assertEquals(1, registry.size());
        assertSame(replacement, registry.get(id));
    }

    @Test
    void collisionKeepsBothValuesSeparate() {
        SampleId first = new SampleId("Aa", 1);
        SampleId second = new SampleId("BB", 1);
        assertNotEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());

        registry.put(first, new DataSample("cat"));
        registry.put(second, new DataSample("dog"));

        assertEquals(2, registry.size());
        assertEquals("cat", registry.get(new SampleId("Aa", 1)).getLabel());
        assertEquals("dog", registry.get(new SampleId("BB", 1)).getLabel());

        registry.remove(first);
        assertEquals(1, registry.size());
        assertEquals("dog", registry.get(second).getLabel());
    }

    @Test
    void removesByEqualKey() {
        SampleId id = new SampleId("images", 7);
        DataSample sample = new DataSample("cat");
        registry.put(id, sample);

        assertSame(sample, registry.remove(new SampleId("images", 7)));
        assertFalse(registry.containsKey(id));
        assertNull(registry.get(id));
        assertNull(registry.remove(id));
        assertEquals(0, registry.size());
    }

    @Test
    void rejectsNullOnInsertion() {
        assertThrows(NullPointerException.class, () -> registry.put(null, new DataSample("cat")));
        assertThrows(NullPointerException.class, () -> registry.put(new SampleId("images", 7), null));
        assertEquals(0, registry.size());
    }
}
