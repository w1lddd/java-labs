package edu.course.lab05;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class SampleFileLoader {
    private static final String HEADER = "id;label;source;featureCount;status";
    private static final String[] FIELDS = HEADER.split(";");

    public LoadResult load(Path path) {
        List<DataSample> samples = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            if (!HEADER.equals(header)) {
                errors.add(new ValidationError(1, "header", "Ожидается заголовок " + HEADER));
                return new LoadResult(samples, errors);
            }

            int lineNumber = 1;
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (!line.isBlank()) {
                    parseLine(line, lineNumber, samples, errors);
                }
            }
        } catch (IOException cause) {
            throw new DataLoadingException("Не удалось прочитать файл " + path, cause);
        }

        return new LoadResult(samples, errors);
    }

    private void parseLine(String line, int lineNumber, List<DataSample> samples, List<ValidationError> errors) {
        String[] parts = line.split(";", -1);
        if (parts.length != FIELDS.length) {
            errors.add(new ValidationError(lineNumber, "row", "Ожидалось 5 полей, получено " + parts.length));
            return;
        }

        for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].strip();
            if (parts[i].isEmpty()) {
                errors.add(new ValidationError(lineNumber, FIELDS[i], "Поле не заполнено"));
                return;
            }
        }

        int featureCount;
        try {
            featureCount = Integer.parseInt(parts[3]);
        } catch (NumberFormatException e) {
            errors.add(new ValidationError(lineNumber, "featureCount", "Ожидалось целое число, получено " + parts[3]));
            return;
        }
        if (featureCount < 0) {
            errors.add(new ValidationError(lineNumber, "featureCount", "Число признаков не может быть отрицательным"));
            return;
        }

        SampleStatus status;
        try {
            status = SampleStatus.valueOf(parts[4]);
        } catch (IllegalArgumentException e) {
            errors.add(new ValidationError(lineNumber, "status", "Неизвестный статус " + parts[4]));
            return;
        }

        samples.add(new DataSample(parts[0], parts[1], parts[2], featureCount, status));
    }
}
