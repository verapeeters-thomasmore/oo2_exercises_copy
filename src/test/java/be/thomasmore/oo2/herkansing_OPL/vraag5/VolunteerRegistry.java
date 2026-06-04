package be.thomasmore.oo2.herkansing_OPL.vraag5;

import java.time.LocalTime;
import java.util.List;

public class VolunteerRegistry {
    private final List<Person> volunteers;

    public VolunteerRegistry(List<Person> volunteers) {
        this.volunteers = volunteers;
    }

    public boolean hasAdultVolunteer(String cityName, LocalTime time) {
        return volunteers.stream()
                .anyMatch(p -> p.city().equalsIgnoreCase(cityName)
                        && p.age() >= 18
                        && time.plusSeconds(1).isAfter(p.availableFrom())
                        && time.minusSeconds(1).isBefore(p.availableUntil()));
    }
}