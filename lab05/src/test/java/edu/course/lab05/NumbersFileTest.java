package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class NumbersFileTest {
    @TempDir
    Path tempDir;

    private List<String> readNumbersFile() throws IOException {
        Path file = tempDir.resolve("numbers.txt");
        Files.write(file, List.of("10", "bad", "20"), StandardCharsets.UTF_8);
        return Files.readAllLines(file, StandardCharsets.UTF_8);
    }

    @Test
    void readsLinesAndKeepsBothNumbers() throws IOException {
        List<String> lines = readNumbersFile();
        assertEquals(List.of("10", "bad", "20"), lines);

        List<Integer> numbers = new ArrayList<>();
        List<String> invalid = new ArrayList<>();
        for (String line : lines) {
            try {
                numbers.add(Integer.parseInt(line));
            } catch (NumberFormatException e) {
                invalid.add(line);
            }
        }

        assertEquals(List.of(10, 20), numbers);
        assertEquals(List.of("bad"), invalid);
    }

    @Test
    void badIsNotAnInteger() throws IOException {
        String bad = readNumbersFile().get(1);
        assertThrows(NumberFormatException.class, () -> Integer.parseInt(bad));
    }
}
