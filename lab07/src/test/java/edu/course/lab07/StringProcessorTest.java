package edu.course.lab07;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;

class StringProcessorTest {
    @Test
    void sortsUppercaseWordsByLengthThenAlphabeticallyWithoutChangingInput() {
        List<String> words = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> original = new ArrayList<>(words);

        List<String> result = StringProcessor.normalizeAndSort(words);

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(original, words);
        assertNotSame(words, result);
    }

    @Test
    void skipsAllEmptyStrings() {
        assertEquals(List.of(), StringProcessor.normalizeAndSort(List.of("", "")));
    }
}
