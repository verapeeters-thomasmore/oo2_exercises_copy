package be.thomasmore.oo2.week6_OPL;

import java.util.Objects;

public record User(String email, String name, int reputationPoints) {

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o==null || !(o instanceof User user)) return false;
        return email != null && email.equalsIgnoreCase(user.email);
    }

    @Override
    public int hashCode() {
        // De hash moet gebaseerd zijn op de kleine letters om consistent te zijn met de equals
        return Objects.hash(email == null ? 0 : email.toLowerCase());
    }
}
