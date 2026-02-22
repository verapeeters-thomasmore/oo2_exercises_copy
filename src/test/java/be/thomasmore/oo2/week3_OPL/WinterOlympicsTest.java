package be.thomasmore.oo2.week3_OPL;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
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
        assertEquals("Johannes Thingnes Bø", athletesFromCsv.get(0).name());
        assertEquals("Norway", athletesFromCsv.get(0).country());
        assertEquals("Biathlon", athletesFromCsv.get(0).sport());
        //achievements with time
        assertEquals("Achievement[eventName=Men's 10km Sprint, rank=1, medal=Gold, score=null, time=24:00.4]",
                athletesFromCsv.get(0).achievements().get(0).toString());
        assertEquals("Achievement[eventName=Men's 20km Individual, rank=3, medal=Bronze, score=null, time=49:18.5]",
                athletesFromCsv.get(0).achievements().get(1).toString());
        //achievements with points
        assertEquals("Achievement[eventName=Women's Big Air, rank=1, medal=Gold, score=188.25, time=null]",
                athletesFromCsv.get(2).achievements().get(0).toString());
        //Did Not Finish
        assertEquals("Achievement[eventName=Women's Giant Slalom, rank=null, medal=None, score=null, time=null]",
                athletesFromCsv.get(11).achievements().get(0).toString());

    }

    @Test
    public void athletesFromNorway() {
        List<String> result = athletesFromCsv.stream()
                .filter(athlete -> athlete.country().equals("Norway"))
                .map(Athlete::name)
                .toList();

        System.out.println(result);
        assertEquals(4, result.size());
        assertEquals("Johannes Thingnes Bø", result.get(0));
        assertEquals("Marte Olsbu Røiseland", result.get(1));
        assertEquals("Therese Johaug", result.get(2));
        assertEquals("Jørgen Graabak", result.get(3));

    }

    @Test
    public void athletesWithGoldMedals() {
        List<Athlete> result = athletesFromCsv.stream()
                .filter(athlete -> athlete.achievements().stream()
                        .anyMatch(achievement -> achievement.medal().equals("Gold")))
                .toList();

        result.forEach(System.out::println);
        assertEquals(29, result.size());
    }

    @Test
    public void medals() {
        List<String> result = athletesFromCsv.stream()
                .flatMap(athlete -> athlete.achievements().stream())
                .map(Achievement::medal)
                .distinct()
                .sorted()
                .toList();

        System.out.println(result);
        assertEquals(4, result.size());
        assertEquals("[Bronze, Gold, None, Silver]", result.toString());
    }

    @Test
    public void totalAchievementsPerAthlete() {
        Map<String, Integer> result = athletesFromCsv.stream()
                .collect(Collectors.toMap(
                        Athlete::name,
                        athlete -> athlete.achievements().size()
                ));

        result.forEach((name, count) -> System.out.println(name + ": " + count));

        assertEquals(3, result.get("Johannes Thingnes Bø"));
        assertEquals(3, result.get("Marte Olsbu Røiseland"));
    }

    @Test
    public void totalMedalsPerAthlete() {
        Map<String, Long> result = athletesFromCsv.stream()
                .collect(Collectors.toMap(
                        Athlete::name,
                        athlete -> athlete.achievements().stream()
                                .filter(achievement -> !achievement.medal().equals("None"))
                                .count()
                ));

        result.forEach((name, count) -> System.out.println(name + ": " + count));

        assertEquals(2, result.get("Johannes Thingnes Bø"));
        assertEquals(3, result.get("Marte Olsbu Røiseland"));
    }

    @Test
    public void athletesPerCountry() {
        Map<String, List<Athlete>> result = athletesFromCsv.stream()
                .collect(Collectors.groupingBy(Athlete::country, Collectors.toList()));

        result.forEach((country, athletes) ->
                System.out.println(country + ": " + athletes.stream().map(Athlete::name).toList()));

        assertEquals(4, result.get("Norway").size());
        assertEquals(3, result.get("Netherlands").size());
    }

    @Test
    public void numberOfAthletesPerCountry() {
        Map<String, Long> result = athletesFromCsv.stream()
                .collect(Collectors.groupingBy(Athlete::country, Collectors.counting()));

        result.forEach((country, count) -> System.out.println(country + ": " + count));

        assertEquals(4, result.get("Norway"));
        assertEquals(3, result.get("Netherlands"));
    }

    @Test
    public void achievementsPerCountry() {
        Map<String, List<Achievement>> result = athletesFromCsv.stream()
                .collect(Collectors.groupingBy(Athlete::country,
                        Collectors.flatMapping(athlete -> athlete.achievements().stream(), Collectors.toList())));

        result.forEach((country, achievements) ->
                System.out.println(country + ": " + achievements.stream().map(Achievement::eventName).toList()));

        assertEquals(11, result.get("Norway").size());
        assertEquals("Men's 10km Sprint", result.get("Norway").get(0).eventName());
        assertEquals("Men's 20km Individual", result.get("Norway").get(1).eventName());
        assertEquals(9, result.get("Netherlands").size());
        assertEquals("Women's 1500m", result.get("Netherlands").get(0).eventName());
        assertEquals("Women's 3000m", result.get("Netherlands").get(1).eventName());
    }

    @Test
    public void achievementsWithMedalsPerCountry() {
        Map<String, List<Achievement>> result = athletesFromCsv.stream()
                .collect(Collectors.groupingBy(Athlete::country,
                        Collectors.flatMapping(athlete ->
                                        athlete.achievements().stream()
                                                .filter(achievement -> !achievement.medal().equals("None")),
                                Collectors.toList())));

        result.forEach((country, achievements) ->
                System.out.println(country + ": " + achievements.stream()
                        .map(achievement -> achievement.eventName() + " (" + achievement.medal() + ")").toList()));

        assertEquals(3, result.get("Japan").size());
        assertEquals("Men's Halfpipe", result.get("Japan").get(0).eventName());
        assertEquals("Gold", result.get("Japan").get(0).medal());
        assertEquals("Men's Normal Hill", result.get("Japan").get(1).eventName());
        assertEquals("Gold", result.get("Japan").get(1).medal());
        assertEquals(2, result.get("Canada").size());
        assertEquals("Men's Slopestyle", result.get("Canada").get(0).eventName());
        assertEquals("Gold", result.get("Canada").get(0).medal());
        assertEquals("Men's Big Air", result.get("Canada").get(1).eventName());
        assertEquals("Bronze", result.get("Canada").get(1).medal());
    }

    @Test
    public void achievementsPerMedal() {
        Map<String, List<Achievement>> result = athletesFromCsv.stream()
                .flatMap(athlete -> athlete.achievements().stream())
                .collect(Collectors.groupingBy(Achievement::medal, Collectors.toList()));

        result.forEach((medal, achievements) ->
                System.out.println(medal + ": " + achievements.stream()
                        .map(Achievement::eventName).toList()));

        assertEquals(4, result.get("Bronze").size());
        assertEquals(44, result.get("Gold").size());
        assertEquals(11, result.get("Silver").size());
    }

}
