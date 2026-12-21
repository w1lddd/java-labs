package edu.course.lab06;

import java.util.List;

public final class Demo {
    public static void main(String[] args) {
        Box<String> textBox = new Box<>("cat");
        Box<Integer> numberBox = new Box<>(128);
        System.out.println("Box<String> = " + textBox.get());
        System.out.println("Box<Integer> = " + numberBox.get());

        Stack<String> stack = new Stack<>();
        stack.push("A");
        stack.push("B");
        System.out.println("peek = " + stack.peek() + ", size = " + stack.size());
        System.out.println("pop = " + stack.pop() + ", затем " + stack.pop());
        System.out.println("Стек пуст: " + stack.isEmpty());

        List<DataSample> samples = List.of(
                new DataSample("S-103", "camera-1", 128, SampleStatus.READY),
                new DataSample("S-102", "sensor-1", 64, SampleStatus.NEW),
                new DataSample("S-101", "camera-1", 64, SampleStatus.READY)
        );

        System.out.println("По статусам: " + SampleAnalytics.countByStatus(samples));
        System.out.println("Уникальные источники: " + SampleAnalytics.uniqueSources(samples));
        System.out.println("Сортировка по числу признаков и ID:");
        for (DataSample sample : SampleAnalytics.sortByFeatureCountAndId(samples)) {
            System.out.println(sample.getId() + " (" + sample.getFeatureCount() + ")");
        }
        System.out.print("Исходный порядок:");
        for (DataSample sample : samples) {
            System.out.print(" " + sample.getId());
        }
        System.out.println();
    }
}
