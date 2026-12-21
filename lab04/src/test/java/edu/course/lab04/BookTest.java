package edu.course.lab04;

import java.util.HashMap;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {
    @Test
    void findsBookByIsbnEvenWhenTitleDiffers() {
        Book first = new Book("9780134685991", "Effective Java");
        Book second = new Book("9780134685991", "Эффективная Java");
        HashMap<Book, String> shelves = new HashMap<>();

        shelves.put(first, "A3");

        assertNotSame(first, second);
        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
        assertEquals("A3", shelves.get(second));
    }

    @Test
    void differentIsbnsAreNotEqual() {
        Book first = new Book("9780134685991", "Effective Java");
        Book second = new Book("9780321356680", "Effective Java");

        assertNotEquals(first, second);
    }

    @Test
    void rejectsNullAndAnotherTypeInEquals() {
        Book book = new Book("9780134685991", "Effective Java");

        assertFalse(book.equals(null));
        assertFalse(book.equals(book.getIsbn()));
    }
}
