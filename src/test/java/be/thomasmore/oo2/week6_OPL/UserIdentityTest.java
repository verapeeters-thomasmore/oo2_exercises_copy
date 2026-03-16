package be.thomasmore.oo2.week6_OPL;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class UserIdentityTest {

    private UserRegistry registry  = new UserRegistry();

    @Test
    void testUserEqualityAndHashCode() {
        User u1 = new User("TEST@school.be", "Alice", 10);
        User u2 = new User("test@school.be", "Alice De Tweede", 50);

        assertEquals(u1, u2, "De identiteit moet enkel op email gebaseerd zijn.");
        assertEquals(u1.hashCode(), u2.hashCode(), "Gelijke objecten moeten dezelfde hash hebben.");

        //deze mogen niet crashen:
        assertNotEquals(u1, null);
        assertNotEquals(u1, "dit is een string");
        assertNotEquals(u1, new User(null, "user zonder email", 0));

    }

    @Test
    void testRegisterUserUniqueness() {
        registry.registerUser(new User("jan@school.be", "Jan", 100));
        boolean secondAttempt = registry.registerUser(new User("JAN@school.be", "Jan Kloon", 200));

        assertFalse(secondAttempt, "Duplicaat email moet false returnen.");
        assertEquals(1, registry.getNumberOfUsers());
    }

    @Test
    void testGetHighReputationNamesFilteringAndSorting() {
        registry.registerUser(new User("c@test.com", "Charlie", 200));
        registry.registerUser(new User("a@test.com", "Alice", 50));
        registry.registerUser(new User("b@test.com", "Bob", 150));

        List<String> result = registry.getHighReputationNames(100);

        assertEquals(List.of("Bob", "Charlie"), result, "Lijst moet gefilterd en alfabetisch zijn.");
    }

    @Test
    void testFindUserByEmail() {
        registry.registerUser(new User("find@me.com", "Gevonden", 10));

        Optional<User> found = registry.findUser("FIND@me.com");

        assertTrue(found.isPresent());
        assertEquals("Gevonden", found.get().name());
        assertTrue(registry.findUser("unknown@test.com").isEmpty());
    }
}