package be.thomasmore.oo2.herkansing_OPL.vraag2;

import java.util.Objects;

public record BookRegistration(long registrationId, String isbn, String title, int availableCopies) {
    public BookRegistration {
        if (registrationId <= 0) throw new IllegalArgumentException("Registration ID must be positive");
        if (isbn == null || isbn.isBlank()) throw new IllegalArgumentException("ISBN must be provided");
        if (isbn.length() != 13) throw new IllegalArgumentException("ISBN must be 13 digits long");
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title must be provided");
        if (availableCopies <= 0) throw new IllegalArgumentException("Available copies must be positive");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof BookRegistration that)) return false;
        return registrationId == that.registrationId && Objects.equals(isbn, that.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(registrationId, isbn);
    }
}
