package edu.course.lab07;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DataAnalyticsTest {
    private final DataSample large = new DataSample("S-103", " Cat ", "camera-1", 128, SampleStatus.READY);
    private final DataSample smallB = new DataSample("S-102", "DOG", "sensor-1", 64, SampleStatus.NEW);
    private final DataSample smallA = new DataSample("S-101", "cat", "camera-1", 64, SampleStatus.READY);
    private final List<DataSample> samples = List.of(large, smallB, smallA);

    @Test
    void emptyListProducesEmptyResults() {
        assertTrue(DataAnalytics.filterByStatus(List.of(), SampleStatus.NEW).isEmpty());
        assertTrue(DataAnalytics.sortedLabels(List.of()).isEmpty());
        assertTrue(DataAnalytics.countBySource(List.of()).isEmpty());
        assertTrue(DataAnalytics.maxByFeatureCount(List.of()).isEmpty());
        assertTrue(DataAnalytics.sortByFeatureCountAndId(List.of()).isEmpty());
    }

    @Test
    void oneSampleIsItsOwnMaximum() {
        DataSample only = new DataSample("S-104", "ЁЖ", "sensor-2", 0, SampleStatus.REJECTED);
        List<DataSample> input = List.of(only);

        assertEquals(input, DataAnalytics.filterByStatus(input, SampleStatus.REJECTED));
        assertEquals(List.of("ёж"), DataAnalytics.sortedLabels(input));
        assertEquals(Map.of("sensor-2", 1L), DataAnalytics.countBySource(input));
        assertEquals(Optional.of(only), DataAnalytics.maxByFeatureCount(input));
        assertEquals(input, DataAnalytics.sortByFeatureCountAndId(input));
    }

    @Test
    void filterPreservesEncounterOrder() {
        assertEquals(List.of(large, smallA), DataAnalytics.filterByStatus(samples, SampleStatus.READY));
    }

    @Test
    void missingStatusGivesEmptyList() {
        assertTrue(DataAnalytics.filterByStatus(samples, SampleStatus.REJECTED).isEmpty());
    }

    @Test
    void normalizesBeforeSortingAndKeepsDuplicateLabels() {
        assertEquals(List.of("cat", "cat", "dog"), DataAnalytics.sortedLabels(samples));
        assertEquals(" Cat ", large.getLabel());
    }

    @Test
    void countsObservationsBySourceInFirstSeenOrder() {
        Map<String, Long> counts = DataAnalytics.countBySource(List.of(smallB, large, smallA));

        assertEquals(Map.of("camera-1", 2L, "sensor-1", 1L), counts);
        assertEquals(List.of("sensor-1", "camera-1"), new ArrayList<>(counts.keySet()));
    }

    @Test
    void findsSampleWithMostFeatures() {
        assertEquals(Optional.of(large), DataAnalytics.maxByFeatureCount(List.of(smallA, large, smallB)));
    }

    @Test
    void sortsEqualFeatureCountsById() {
        assertEquals(List.of(smallA, smallB, large), DataAnalytics.sortByFeatureCountAndId(samples));
    }

    @Test
    void featureCountTakesPriorityOverId() {
        DataSample firstById = new DataSample("A", "dog", "sensor-1", 200, SampleStatus.NEW);
        assertEquals(List.of(large, firstById),
                DataAnalytics.sortByFeatureCountAndId(List.of(firstById, large)));
    }

    @Test
    void analyticsLeaveMutableInputUnchanged() {
        List<DataSample> input = new ArrayList<>(samples);

        DataAnalytics.filterByStatus(input, SampleStatus.NEW);
        DataAnalytics.sortedLabels(input);
        DataAnalytics.countBySource(input);
        DataAnalytics.maxByFeatureCount(input);
        List<DataSample> sorted = DataAnalytics.sortByFeatureCountAndId(input);

        assertNotSame(input, sorted);
        assertEquals(samples, input);
    }
}
