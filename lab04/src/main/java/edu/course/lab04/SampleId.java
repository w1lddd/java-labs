package edu.course.lab04;

import java.util.Objects;

public final class SampleId {
    private final String datasetName;
    private final int number;

    public SampleId(String datasetName, int number) {
        this.datasetName = Objects.requireNonNull(datasetName);
        this.number = number;
    }

    public String getDatasetName() {
        return datasetName;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof SampleId id)) {
            return false;
        }
        return number == id.number && datasetName.equals(id.datasetName);
    }

    @Override
    public int hashCode() {
        return 31 * datasetName.hashCode() + number;
    }
}
