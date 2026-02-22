package be.thomasmore.oo2.week3_OPL;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;
import static java.util.Comparator.comparing;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class WinterOlympicsTest {
    private List<Athlete> athletesFromCsv;

    public WinterOlympicsTest() {
        athletesFromCsv = readAndMapCSV("week3/winter_olympics.csv", this::mapToAthlete);
    }

    private Athlete mapToAthlete(String[] parts) {
        String id = parts[0];
        String name = parts[1];
        String country = parts[2];
        String sport = parts[3];
        String achievementsString = parts[4].substring(1, parts[4].length() - 1); // Remove []
        List<Achievement> achievements = Arrays.stream(achievementsString.split(","))
                .map(this::mapToAchievement)
                .collect(Collectors.toList());
        return new Athlete(id, name, country, sport, achievements);
    }

    private Achievement mapToAchievement(String s) {
        String[] achievementParts = s.trim().split("\\|");
        Integer rank = null;
        if (!achievementParts[1].equals("DNF")) {
            rank = Integer.parseInt(achievementParts[1]);
        }
        Double score = null;
        if (achievementParts.length > 3 && !achievementParts[3].isEmpty()) {
            score = Double.parseDouble(achievementParts[3]);
        }
        String time = null;
        if (achievementParts.length > 4 && !achievementParts[4].isEmpty()) {
            time = achievementParts[4];
        }
        return new Achievement(achievementParts[0], rank, achievementParts[2], score, time);
    }

    @Test
    public void allAthletes() {
        athletesFromCsv.forEach(System.out::println);
        assertEquals(30, athletesFromCsv.size());
    }

    @Test
    public void athletesFromNorway() {
        List<String> result = athletesFromCsv.stream()
                .filter(athlete -> athlete.country().equals("Norway"))
                .map(Athlete::name)
                .toList();

        System.out.println(result);
        assertEquals(4, result.size());
    }

    @Test
    public void athletesWithGoldMedals() {
        List<String> result = athletesFromCsv.stream()
                .filter(athlete -> athlete.achievements().stream()
                        .anyMatch(achievement -> achievement.medal().equals("Gold")))
                .map(Athlete::name)
                .toList();

        System.out.println(result);
        assertEquals(27, result.size());
    }

    @Test
    public void totalMedalsPerCountry() {
        // This is a bit more complex, maybe for later exercises
    }
}
