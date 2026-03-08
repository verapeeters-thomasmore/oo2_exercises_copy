package be.thomasmore.oo2.week5.optional;

import java.util.Optional;

public class MyDataLayerV2 {
    record Person(Long id, String name, int age) {
    }

    // meaning of this function in my application:
    // This implies the caller expects the record to exist
    // (e.g., clicking a "View Profile" link for an ID that was just on the screen).
    // If it's missing, the system is in an illegal state.
    // A RuntimeException is appropriate here.
    public Person getPersonById(Long id) {
        if (id == 1L) {
            return new Person(1L, "John Doe", 30);
        } else if (id == 2L) {
            return new Person(2L, "Jane Smith", 25);
        } else {
            throw new RuntimeException("No person with id " + id);
        }
    }

    // meaning of this function in my application:
    // This implies a search.
    // It is perfectly "normal" for a search to yield no results.
    // Returning an Optional makes it obvious that it is possible that the Person is not found
    public Optional<Person> findPersonByName(String name) {
        if ("John Doe".equals(name)) {
            return Optional.of(new Person(1L, "John Doe", 30));
        } else if ("Jane Smith".equals(name)) {
            return Optional.of(new Person(2L, "Jane Smith", 25));
        } else {
            return Optional.empty();
        }
    }

}

