package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Demo {
    public static void main(String[] args) throws IOException {
        List<String> lines = List.of(
                "id;label;source;featureCount;status",
                "S-101;кот;камера-1;128;READY",
                "S-102;пёс;камера-2;bad;NEW",
                "S-103;лиса;камера-3;32;UNKNOWN",
                "S-104;ёж;камера-1;64;NEW"
        );
        SampleFileLoader loader = new SampleFileLoader();
        Path file = Files.createTempFile("samples-", ".txt");
        try {
            Files.write(file, lines, StandardCharsets.UTF_8);
            System.out.println("Исходный файл");
            for (int i = 0; i < lines.size(); i++) {
                System.out.println((i + 1) + "  " + lines.get(i));
            }

            LoadResult result = loader.load(file);
            System.out.println("\nПринято наблюдений: " + result.getSamples().size());
            for (DataSample sample : result.getSamples()) {
                System.out.println(sample.getId() + "  " + sample.getLabel() + "  " + sample.getStatus());
            }

            System.out.println("\nОшибок в строках: " + result.getErrors().size());
            for (ValidationError error : result.getErrors()) {
                System.out.printf("Строка %d, поле %s. %s%n",
                        error.getLineNumber(), error.getField(), error.getMessage());
            }
        } finally {
            Files.deleteIfExists(file);
        }

        System.out.println("\nПовторная загрузка после удаления файла");
        try {
            loader.load(file);
        } catch (DataLoadingException e) {
            System.out.println("Причина ошибки: " + e.getCause().getClass().getSimpleName());
        }
    }
}
