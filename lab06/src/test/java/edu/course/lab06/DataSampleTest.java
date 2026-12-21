package edu.course.lab06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DataSampleTest {
    @Test
    void storesFieldsAndAcceptsZeroFeatures() {
        DataSample sample = new DataSample("S-101", "camera-1", 0, SampleStatus.NEW);
        assertEquals("S-101", sample.getId());
        assertEquals("camera-1", sample.getSource());
        assertEquals(0, sample.getFeatureCount());
        assertEquals(SampleStatus.NEW, sample.getStatus());
    }

    @Test
    void rejectsMissingIdOrSource() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(null, "camera-1", 64, SampleStatus.NEW));
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(" ", "camera-1", 64, SampleStatus.NEW));
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("S-101", null, 64, SampleStatus.NEW));
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("S-101", "", 64, SampleStatus.NEW));
    }

    @Test
    void rejectsNegativeCountOrMissingStatus() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("S-101", "camera-1", -1, SampleStatus.NEW));
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample("S-101", "camera-1", 64, null));
    }
}
