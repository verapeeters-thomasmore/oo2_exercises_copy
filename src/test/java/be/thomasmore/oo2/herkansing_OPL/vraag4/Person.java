package be.thomasmore.oo2.herkansing_OPL.vraag4;

import java.time.LocalTime;

public record Person (String name, int age, String city, LocalTime availableFrom, LocalTime availableUntil) {
}
