package edu.course.lab07;

public final class DataSample {
    private final String id;
    private final String label;
    private final String source;
    private final int featureCount;
    private final SampleStatus status;

    public DataSample(String id, String label, String source, int featureCount, SampleStatus status) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Идентификатор не должен быть пустым");
        }
        if (label == null || label.isBlank()) {
            throw new IllegalArgumentException("Метка не должна быть пустой");
        }
        if (source == null || source.isBlank()) {
            throw new IllegalArgumentException("Источник не должен быть пустым");
        }
        if (featureCount < 0) {
            throw new IllegalArgumentException("Число признаков не может быть отрицательным");
        }
        if (status == null) {
            throw new IllegalArgumentException("Статус не должен быть null");
        }
        this.id = id;
        this.label = label;
        this.source = source;
        this.featureCount = featureCount;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public int getFeatureCount() {
        return featureCount;
    }

    public SampleStatus getStatus() {
        return status;
    }
}
