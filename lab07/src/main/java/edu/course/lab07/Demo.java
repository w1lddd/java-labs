package edu.course.lab07;

import java.util.ArrayList;
import java.util.List;

public final class Demo {
    public static void main(String[] args) {
        List<String> words = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        System.out.println("Подготовка: " + StringProcessor.normalizeAndSort(words));

        List<DataSample> samples = List.of(
                new DataSample("S-103", " Cat ", "camera-1", 128, SampleStatus.READY),
                new DataSample("S-102", "DOG", "sensor-1", 64, SampleStatus.NEW),
                new DataSample("S-101", "cat", "camera-1", 64, SampleStatus.READY)
        );

        System.out.println("Исходные наблюдения:");
        samples.forEach(sample -> System.out.println(sample.getId() + "  «" + sample.getLabel()
                + "»  " + sample.getSource() + "  " + sample.getFeatureCount() + "  " + sample.getStatus()));

        System.out.println("Готовые: " + ids(DataAnalytics.filterByStatus(samples, SampleStatus.READY)));
        System.out.println("Метки: " + DataAnalytics.sortedLabels(samples));
        System.out.println("По источникам: " + DataAnalytics.countBySource(samples));
        System.out.println("Больше всего признаков: " + bestId(samples));
        System.out.println("Максимум в пустом списке: " + bestId(List.of()));
        System.out.println("По числу признаков и ID: " + ids(DataAnalytics.sortByFeatureCountAndId(samples)));
        System.out.println("Исходный порядок: " + ids(samples));
    }

    private static List<String> ids(List<DataSample> samples) {
        return samples.stream().map(DataSample::getId).toList();
    }

    private static String bestId(List<DataSample> samples) {
        return DataAnalytics.maxByFeatureCount(samples)
                .map(DataSample::getId)
                .orElse("нет наблюдений");
    }
}
