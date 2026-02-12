package be.thomasmore.oo2.weekX_OPL.optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class OptionalTest {
    static class Address {
        private final Optional<String> streetName;
        public Address(String street) {
            this.streetName = Optional.ofNullable(street);
        }
        public Optional<String> getStreetName() {
            return streetName;
        }
    }

    static class User {
        private final Optional<Address> address;
        public User(Address address) {
            this.address = Optional.ofNullable(address);
        }
        public Optional<Address> getAddress() {
            return address;
        }
    }

    /** Gebruikt flatMap om door de Optional-keten (User -> Address -> Street) te navigeren. */
    private Optional<String> getStreetName(User user) {
        return user.getAddress()
                // flatMap is nodig omdat getAddress() een Optional teruggeeft.
                .flatMap(Address::getStreetName);
    }

    @Test
    void getStreetName_AddressFound_ReturnsValue() {
        // Case 1: Alles aanwezig
        User completeUser = new User(new Address("Grote Markt"));

        Optional<String> street1 = getStreetName(completeUser);

        // Gebruik map() en ifPresent() om de output in hoofdletters te zetten
        street1.map(String::toUpperCase)
                .ifPresent(s -> System.out.println("Straat gevonden: " + s));

        assertEquals("Grote Markt", street1.orElseThrow());
    }

    @Test
    void getStreetName_AddressNotFound_ThrowsException() {
        // Case 2: Adres ontbreekt
        User noAddressUser = new User(null);
        Optional<String> street2 = getStreetName(noAddressUser);

        // Gebruik orElseThrow om een Exception te genereren bij afwezigheid
        try {
            street2.orElseThrow(() -> new RuntimeException("Fout: Adres ontbreekt voor gebruiker!"));

            fail("Exception expected at this point!");
        } catch (RuntimeException e) {
            System.out.println("Exception zoals verwacht: " + e.getMessage());
        }

        // Case 3: Adres aanwezig, maar straatnaam ontbreekt (simulatie van null)
        User nullStreetUser = new User(new Address(null));
        Optional<String> street3 = getStreetName(nullStreetUser);

        assertFalse(street3.isPresent()); // Output: false
    }
}
