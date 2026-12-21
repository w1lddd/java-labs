package edu.course.lab07;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public final class DataAnalytics {
    private DataAnalytics() {
    }

    public static List<DataSample> filterByStatus(List<DataSample> samples, SampleStatus status) {
        return samples.stream()
                .filter(sample -> sample.getStatus() == status)
                .toList();
    }

    public static List<String> sortedLabels(List<DataSample> samples) {
        return samples.stream()
                .map(DataSample::getLabel)
                .map(label -> label.strip().toLowerCase(Locale.ROOT))
                .sorted()
                .toList();
    }

    public static Map<String, Long> countBySource(List<DataSample> samples) {
        return samples.stream()
                .collect(Collectors.groupingBy(DataSample::getSource,
                        LinkedHashMap::new, Collectors.counting()));
    }

    public static Optional<DataSample> maxByFeatureCount(List<DataSample> samples) {
        return samples.stream()
                .max(Comparator.comparingInt(DataSample::getFeatureCount));
    }

    public static List<DataSample> sortByFeatureCountAndId(List<DataSample> samples) {
        return samples.stream()
                .sorted(Comparator.comparingInt(DataSample::getFeatureCount)
                        .thenComparing(DataSample::getId))
                .toList();
    }
}
