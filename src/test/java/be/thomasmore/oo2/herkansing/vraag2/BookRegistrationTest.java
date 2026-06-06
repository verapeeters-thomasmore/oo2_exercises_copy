package be.thomasmore.oo2.herkansing.vraag2;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class BookRegistrationTest {
/*
    private static final String VALID_ISBN  = "9780451524935"; // exactly 13 chars
    private static final String VALID_TITLE = "A Book Title";

    // --- validation: registrationId ---

    @Test
    void validation_registrationIdPositive_valid() {
        new BookRegistration(1L, VALID_ISBN, VALID_TITLE, 1);
        new BookRegistration(Long.MAX_VALUE, VALID_ISBN, VALID_TITLE, 1);
    }

    @Test
    void validation_registrationIdZeroOrNegative_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(0L, VALID_ISBN, VALID_TITLE, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(-1L, VALID_ISBN, VALID_TITLE, 1));
    }

    // --- validation: isbn ---

    @Test
    void validation_isbn13Chars_valid() {
        new BookRegistration(1L, "1234567890123", VALID_TITLE, 1);
    }

    @Test
    void validation_isbnNull_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, null, VALID_TITLE, 1));
    }

    @Test
    void validation_isbnBlank_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, "   ", VALID_TITLE, 1));
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, "", VALID_TITLE, 1));
    }

    @Test
    void validation_isbnNot13Chars_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, "123456789012",   VALID_TITLE, 1)); // 12 chars
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, "12345678901234", VALID_TITLE, 1)); // 14 chars
    }

    // --- validation: title ---

    @Test
    void validation_titleNull_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, VALID_ISBN, null, 1));
    }

    @Test
    void validation_titleBlank_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, VALID_ISBN, "   ", 1));
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, VALID_ISBN, "", 1));
    }

    // --- validation: availableCopies ---

    @Test
    void validation_availableCopiesPositive_valid() {
        new BookRegistration(1L, VALID_ISBN, VALID_TITLE, 1);
        new BookRegistration(1L, VALID_ISBN, VALID_TITLE, 100);
    }

    @Test
    void validation_availableCopiesZeroOrNegative_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, VALID_ISBN, VALID_TITLE, 0));
        assertThrows(IllegalArgumentException.class,
                () -> new BookRegistration(1L, VALID_ISBN, VALID_TITLE, -1));
    }

    // --- accessors ---

    @Test
    void accessors_returnConstructorValues() {
        BookRegistration r = new BookRegistration(42L, VALID_ISBN, VALID_TITLE, 5);
        assertEquals(42L,         r.registrationId());
        assertEquals(VALID_ISBN,  r.isbn());
        assertEquals(VALID_TITLE, r.title());
        assertEquals(5,           r.availableCopies());
    }

   // --- identity ---

    @Test
    void identity_sameRegistrationIdAndIsbn_areEqual() {
        BookRegistration a = new BookRegistration(1L, VALID_ISBN, VALID_TITLE,  3);
        BookRegistration b = new BookRegistration(1L, VALID_ISBN, "Other Title", 9);
        assertEquals(a, b);
    }

    @Test
    void identity_differentRegistrationId_notEqual() {
        BookRegistration a = new BookRegistration(1L, VALID_ISBN, VALID_TITLE, 1);
        BookRegistration b = new BookRegistration(2L, VALID_ISBN, VALID_TITLE, 1);
        assertNotEquals(a, b);
    }

    @Test
    void identity_differentIsbn_notEqual() {
        BookRegistration a = new BookRegistration(1L, "9780451524935", VALID_TITLE, 1);
        BookRegistration b = new BookRegistration(1L, "9780142407332", VALID_TITLE, 1);
        assertNotEquals(a, b);
    }

    @Test
    void identity_nonBookRegistrationObject_notEqual() {
        BookRegistration a = new BookRegistration(1L, VALID_ISBN, VALID_TITLE, 1);
        assertNotEquals(a, "not a BookRegistration");
        assertNotEquals(a, null);
    }

    // --- unicity ---

    @Test
    void unicity_equalObjects() {
        BookRegistration a = new BookRegistration(1L, VALID_ISBN, VALID_TITLE,  3);
        BookRegistration b = new BookRegistration(1L, VALID_ISBN, "Other Title", 9);
        Set<BookRegistration> set = new java.util.HashSet<>();
        set.add(a);
        set.add(b);
        assertEquals(1, set.size());
    }

    @Test
    void unicity_differentRegistrationId() {
        BookRegistration a = new BookRegistration(1L, VALID_ISBN, VALID_TITLE, 1);
        BookRegistration b = new BookRegistration(2L, VALID_ISBN, VALID_TITLE, 1);
        Set<BookRegistration> set = Set.of(a, b);
        assertEquals(2, set.size());
    }

 */
}
