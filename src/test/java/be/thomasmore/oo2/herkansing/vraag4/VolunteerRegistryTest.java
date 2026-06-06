package be.thomasmore.oo2.herkansing.vraag4;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class VolunteerRegistryTest {
    /*
    VolunteerRegistry volunteerRegistry = new VolunteerRegistry(List.of(
            new Person("Jan Janssens", 25, "Antwerpen", LocalTime.of(9, 0), LocalTime.of(17, 0)),
            new Person("Annelies De Smet", 34, "Gent", LocalTime.of(13, 0), LocalTime.of(21, 0)),
            new Person("Bart Peeters", 19, "Mechelen", LocalTime.of(8, 30), LocalTime.of(12, 30)),
            new Person("Sofie Claes", 42, "Leuven", LocalTime.of(18, 0), LocalTime.of(22, 0)),
            new Person("Dries Maes", 28, "Antwerpen", LocalTime.of(14, 0), LocalTime.of(20, 0)),
            new Person("Hanne Willems", 50, "Brugge", LocalTime.of(10, 0), LocalTime.of(15, 0)),
            new Person("Kevins Mertens", 22, "Hasselt", LocalTime.of(7, 0), LocalTime.of(11, 0)),
            new Person("Laura Jacobs", 31, "Gent", LocalTime.of(16, 0), LocalTime.of(19, 0)),
            new Person("Stijn Goossens", 45, "Sint-Niklaas", LocalTime.of(9, 0), LocalTime.of(12, 0)),
            new Person("Eline Michiels", 27, "Leuven", LocalTime.of(12, 0), LocalTime.of(14, 0)),
            new Person("Thomas Wauters", 38, "Mechelen", LocalTime.of(17, 30), LocalTime.of(21, 30)),
            new Person("Charlotte Pauwels", 23, "Antwerpen", LocalTime.of(19, 0), LocalTime.of(23, 0)),
            new Person("Dieter Devos", 55, "Brugge", LocalTime.of(8, 0), LocalTime.of(16, 0)),
            new Person("Lotte Verhoeven", 20, "Gent", LocalTime.of(11, 0), LocalTime.of(15, 0)),
            new Person("Sander Dubois", 29, "Kortrijk", LocalTime.of(13, 0), LocalTime.of(18, 0)),
            new Person("Veerle Beckers", 48, "Hasselt", LocalTime.of(15, 0), LocalTime.of(22, 0)),
            new Person("Filip Hermans", 61, "Aalst", LocalTime.of(10, 0), LocalTime.of(14, 0)),
            new Person("Sarah Lemmens", 26, "Leuven", LocalTime.of(8, 0), LocalTime.of(17, 0)),
            new Person("Mathias Smets", 33, "Sint-Niklaas", LocalTime.of(14, 0), LocalTime.of(22, 0)),
            new Person("Inge Van Damme", 41, "Kortrijk", LocalTime.of(9, 30), LocalTime.of(12, 30))
    ));

    // --- hasAdultVolunteer ---

    @Test
    void hasAdultVolunteer_matchingAdultAvailable_returnsTrue() {
        // Jan Janssens (25, Antwerpen, 09:00-17:00) is available
        assertTrue(volunteerRegistry.hasAdultVolunteer("Antwerpen", LocalTime.of(12, 0)));
    }

    @Test
    void hasAdultVolunteer_unknownCity_returnsFalse() {
        assertFalse(volunteerRegistry.hasAdultVolunteer("Brussel", LocalTime.of(12, 0)));
    }

    @Test
    void hasAdultVolunteer_allVolunteersInCityOutsideTimeWindow_returnsFalse() {
        // Antwerpen windows: Jan 09:00-17:00, Dries 14:00-20:00, Charlotte 19:00-23:00
        assertFalse(volunteerRegistry.hasAdultVolunteer("Antwerpen", LocalTime.of(6, 0)));
    }

    @Test
    void hasAdultVolunteer_cityNameCaseInsensitive_returnsTrue() {
        assertTrue(volunteerRegistry.hasAdultVolunteer("antwerpen", LocalTime.of(12, 0)));
        assertTrue(volunteerRegistry.hasAdultVolunteer("ANTWERPEN", LocalTime.of(12, 0)));
    }

    @Test
    void hasAdultVolunteer_timeExactlyAtAvailableFrom_returnsTrue() {
        // Jan Janssens available from exactly 09:00
        assertTrue(volunteerRegistry.hasAdultVolunteer("Antwerpen", LocalTime.of(9, 0)));
    }

    @Test
    void hasAdultVolunteer_timeExactlyAtAvailableUntil_returnsTrue() {
        // Jan Janssens available until exactly 17:00
        assertTrue(volunteerRegistry.hasAdultVolunteer("Antwerpen", LocalTime.of(17, 0)));
    }

    @Test
    void hasAdultVolunteer_timeOneMinuteBeforeAvailableFrom_returnsFalse() {
        // Jan Janssens starts at 09:00; at 08:59 no Antwerpen volunteer is available yet
        assertFalse(volunteerRegistry.hasAdultVolunteer("Antwerpen", LocalTime.of(8, 59)));
    }

    @Test
    void hasAdultVolunteer_timeOneMinuteAfterLastVolunteerEnds_returnsFalse() {
        // Charlotte Pauwels (Antwerpen) ends at 23:00; at 23:01 no one is available
        assertFalse(volunteerRegistry.hasAdultVolunteer("Antwerpen", LocalTime.of(23, 1)));
    }

    @Test
    void hasAdultVolunteer_noAdultInCity_returnsFalse() {
        VolunteerRegistry minorOnly = new VolunteerRegistry(List.of(
                new Person("Minor", 17, "Antwerpen", LocalTime.of(9, 0), LocalTime.of(17, 0))
        ));
        assertFalse(minorOnly.hasAdultVolunteer("Antwerpen", LocalTime.of(12, 0)));
    }

    @Test
    void hasAdultVolunteer_emptyRegistry_returnsFalse() {
        VolunteerRegistry empty = new VolunteerRegistry(List.of());
        assertFalse(empty.hasAdultVolunteer("Antwerpen", LocalTime.of(12, 0)));
    }
    */
}