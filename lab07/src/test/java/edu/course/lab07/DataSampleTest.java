package edu.course.lab07;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class DataSampleTest {
    @Test
    void rejectsMissingId() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(null, "cat", "cam", 2, SampleStatus.NEW));
    }

    @Test
    void rejectsBlankLabel() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("S1", "  ", "cam", 2, SampleStatus.NEW));
    }

    @Test
    void rejectsEmptySource() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("S1", "cat", "", 2, SampleStatus.NEW));
    }

    @Test
    void rejectsNegativeFeatureCount() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("S1", "cat", "cam", -1, SampleStatus.NEW));
    }

    @Test
    void rejectsMissingStatus() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("S1", "cat", "cam", 2, null));
    }
}
