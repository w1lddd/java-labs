package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SampleFileLoaderTest {
    private static final String HEADER = "id;label;source;featureCount;status";
    private static final String ROW = "S-101;cat;camera-1;128;READY";
    private final SampleFileLoader loader = new SampleFileLoader();

    @TempDir
    Path tempDir;

    private LoadResult load(String... lines) throws IOException {
        Path file = tempDir.resolve("samples.txt");
        Files.write(file, List.of(lines), StandardCharsets.UTF_8);
        return loader.load(file);
    }

    private void checkError(ValidationError error, int line, String field) {
        assertEquals(line, error.getLineNumber());
        assertEquals(field, error.getField());
        assertFalse(error.getMessage().isBlank());
    }

    @Test
    void readsAllFiveFields() throws IOException {
        LoadResult result = load(HEADER, ROW);
        assertTrue(result.getErrors().isEmpty());
        assertEquals(1, result.getSamples().size());

        DataSample sample = result.getSamples().get(0);
        assertEquals("S-101", sample.getId());
        assertEquals("cat", sample.getLabel());
        assertEquals("camera-1", sample.getSource());
        assertEquals(128, sample.getFeatureCount());
        assertEquals(SampleStatus.READY, sample.getStatus());
    }

    @Test
    void acceptsCyrillicAndZeroFeatures() throws IOException {
        LoadResult result = load(HEADER, "S-102; ёж ;камера-2;0;NEW");
        assertTrue(result.getErrors().isEmpty());
        DataSample sample = result.getSamples().get(0);
        assertEquals("ёж", sample.getLabel());
        assertEquals("камера-2", sample.getSource());
        assertEquals(0, sample.getFeatureCount());
        assertEquals(SampleStatus.NEW, sample.getStatus());
    }

    @Test
    void emptyFileHasNoHeader() throws IOException {
        LoadResult result = load();
        assertTrue(result.getSamples().isEmpty());
        assertEquals(1, result.getErrors().size());
        checkError(result.getErrors().get(0), 1, "header");
    }

    @Test
    void refusesToReadRowsUnderWrongHeader() throws IOException {
        LoadResult result = load("label;id;source;featureCount;status", ROW);
        assertTrue(result.getSamples().isEmpty());
        assertEquals(1, result.getErrors().size());
        checkError(result.getErrors().get(0), 1, "header");
    }

    @Test
    void headerAndBlankLinesProduceEmptyResult() throws IOException {
        LoadResult result = load(HEADER, "", "   ");
        assertTrue(result.getSamples().isEmpty());
        assertTrue(result.getErrors().isEmpty());
    }

    @Test
    void rejectsBlankFieldsIncludingLastField() throws IOException {
        LoadResult result = load(HEADER,
                ";cat;camera;10;READY",
                "a;   ;camera;10;READY",
                "b;cat;;10;READY",
                "c;cat;camera;;READY",
                "d;cat;camera;10;");
        assertTrue(result.getSamples().isEmpty());
        List<ValidationError> errors = result.getErrors();
        assertEquals(5, errors.size());
        checkError(errors.get(0), 2, "id");
        checkError(errors.get(1), 3, "label");
        checkError(errors.get(2), 4, "source");
        checkError(errors.get(3), 5, "featureCount");
        checkError(errors.get(4), 6, "status");
    }

    @Test
    void rejectsInvalidCounts() throws IOException {
        LoadResult result = load(HEADER,
                "a;cat;camera;bad;READY",
                "b;cat;camera;2147483648;NEW",
                "c;cat;camera;-1;READY");
        assertTrue(result.getSamples().isEmpty());
        assertEquals(3, result.getErrors().size());
        checkError(result.getErrors().get(0), 2, "featureCount");
        checkError(result.getErrors().get(1), 3, "featureCount");
        checkError(result.getErrors().get(2), 4, "featureCount");
    }

    @Test
    void rejectsUnknownStatus() throws IOException {
        LoadResult result = load(HEADER, "a;cat;camera;32;UNKNOWN");
        assertTrue(result.getSamples().isEmpty());
        assertEquals(1, result.getErrors().size());
        checkError(result.getErrors().get(0), 2, "status");
    }

    @Test
    void rejectsMissingAndExtraColumns() throws IOException {
        LoadResult result = load(HEADER, "a;cat;camera;1", ROW + ";extra");
        assertTrue(result.getSamples().isEmpty());
        assertEquals(2, result.getErrors().size());
        checkError(result.getErrors().get(0), 2, "row");
        checkError(result.getErrors().get(1), 3, "row");
    }

    @Test
    void keepsGoodRowsAndCountsBlankLinesInLineNumbers() throws IOException {
        LoadResult result = load(HEADER, ROW, "", "a;cat;camera;bad;NEW",
                "b;dog;camera;64;UNKNOWN", "c;fox;camera;8;REJECTED");

        assertEquals(2, result.getSamples().size());
        assertEquals("S-101", result.getSamples().get(0).getId());
        assertEquals("c", result.getSamples().get(1).getId());
        assertEquals(SampleStatus.REJECTED, result.getSamples().get(1).getStatus());
        assertEquals(2, result.getErrors().size());
        checkError(result.getErrors().get(0), 4, "featureCount");
        checkError(result.getErrors().get(1), 5, "status");
    }

    @Test
    void missingFilePreservesCause() {
        Path missing = tempDir.resolve("missing.txt");
        DataLoadingException error = assertThrows(DataLoadingException.class, () -> loader.load(missing));
        assertInstanceOf(IOException.class, error.getCause());
        assertTrue(error.getMessage().contains("missing.txt"));
    }

    @Test
    void unreadableSourcePreservesCause() {
        DataLoadingException error = assertThrows(DataLoadingException.class, () -> loader.load(tempDir));
        assertInstanceOf(IOException.class, error.getCause());
    }
}
