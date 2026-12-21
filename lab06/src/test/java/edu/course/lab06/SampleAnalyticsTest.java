package edu.course.lab06;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SampleAnalyticsTest {
    private final DataSample large = new DataSample("S-103", "camera-1", 128, SampleStatus.READY);
    private final DataSample smallB = new DataSample("S-102", "sensor-1", 64, SampleStatus.NEW);
    private final DataSample smallA = new DataSample("S-101", "camera-1", 64, SampleStatus.READY);

    @Test
    void countsEveryObservationOnceByStatus() {
        assertEquals(Map.of(SampleStatus.NEW, 1, SampleStatus.READY, 2),
                SampleAnalytics.countByStatus(List.of(large, smallB, smallA)));
    }

    @Test
    void includesRejectedWhenItOccurs() {
        DataSample rejected = new DataSample("S-104", "sensor-1", 0, SampleStatus.REJECTED);
        assertEquals(Map.of(SampleStatus.REJECTED, 1),
                SampleAnalytics.countByStatus(List.of(rejected)));
    }

    @Test
    void keepsFirstOccurrenceOfEachSource() {
        assertEquals(List.of("camera-1", "sensor-1"),
                new ArrayList<>(SampleAnalytics.uniqueSources(List.of(large, smallB, smallA))));
    }

    @Test
    void sortsByFeatureCountThenIdWithoutChangingOriginalList() {
        List<DataSample> original = new ArrayList<>(List.of(large, smallB, smallA));
        List<DataSample> sorted = SampleAnalytics.sortByFeatureCountAndId(original);

        assertEquals(List.of(smallA, smallB, large), sorted);
        assertEquals(List.of(large, smallB, smallA), original);
        assertNotSame(original, sorted);
    }

    @Test
    void featureCountTakesPriorityOverId() {
        DataSample firstById = new DataSample("A", "camera-1", 128, SampleStatus.READY);
        DataSample firstByCount = new DataSample("Z", "camera-1", 0, SampleStatus.READY);
        assertEquals(List.of(firstByCount, firstById),
                SampleAnalytics.sortByFeatureCountAndId(List.of(firstById, firstByCount)));
    }

    @Test
    void returnsEmptyCollectionsForEmptyInput() {
        assertTrue(SampleAnalytics.countByStatus(List.of()).isEmpty());
        assertTrue(SampleAnalytics.uniqueSources(List.of()).isEmpty());
        assertTrue(SampleAnalytics.sortByFeatureCountAndId(List.of()).isEmpty());
    }
}
