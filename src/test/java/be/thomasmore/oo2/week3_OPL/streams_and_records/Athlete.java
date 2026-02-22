package be.thomasmore.oo2.week3_OPL.streams_and_records;

import java.util.List;

public record Athlete(String id, String name, String country, String sport, List<Achievement> achievements) {
}
