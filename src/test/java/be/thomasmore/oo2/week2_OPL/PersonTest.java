package be.thomasmore.oo2.week2_OPL;

import org.junit.jupiter.api.Test;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PersonTest {
    private List<Person> persons = readAndMapCSV("week2/persons.csv", parts -> new Person(parts[0], Integer.parseInt(parts[1]), parts[2]));

    @Test
    public void allPersons() {
        System.out.println(persons);
        assertEquals(35, persons.size());
        assertEquals("Jan", persons.get(0).getName());
        assertEquals(16, persons.get(0).getAge());
        assertEquals("Antwerpen", persons.get(0).getCity());
    }

    @Test
    public void personsAgeStats() {
        IntSummaryStatistics summary = persons.stream()
                .mapToInt(Person::getAge)
                .summaryStatistics();

        assertEquals(16, summary.getMin());
        assertEquals(45, summary.getMax());

        System.out.println(summary.getAverage());
        assertEquals(23.6, summary.getAverage(), 0.1); //check doubles with delta
        assertTrue(Math.abs(summary.getAverage() - 23.6) <= 0.1); //meaning of assertEquals with delta
        assertEquals(23.6, Math.round(summary.getAverage() * 10.0) / 10.0); //another way
    }

    @Test
    public void personsSortByAge() {
        List<Person> sortedPersons = persons.stream()
                .sorted((leftPerson, rightPerson) -> Integer.compare(leftPerson.getAge(), rightPerson.getAge()))
                .toList();

        System.out.println(sortedPersons);

        assertEquals("Jan", sortedPersons.get(0).getName());
        assertEquals(16, sortedPersons.get(0).getAge());
        assertEquals("Maria", sortedPersons.get(1).getName());
        assertEquals("Jef", sortedPersons.getLast().getName());
        assertEquals(45, sortedPersons.getLast().getAge());
    }

    @Test
    public void personsAreNamesUnique() {
        List<String> uniqueNames = persons.stream()
                .map(person -> person.getName())
                .distinct()
                .toList();
        boolean areNamesUnique = persons.size() == uniqueNames.size();
        assertEquals(true, areNamesUnique);
    }


    @Test
    public void personsYoungerThen20() {
        List<Person> youngerThen20 = persons.stream()
                .filter(person -> person.getAge() < 20)
                .toList();

        System.out.println(youngerThen20);

        assertEquals(11, youngerThen20.size());
    }

    @Test
    public void personsOlderThen40() {
        List<Person> olderThen40 = persons.stream()
                .filter(person -> person.getAge() > 40)
                .toList();

        System.out.println(olderThen40);

        assertEquals(1, olderThen40.size());
        assertEquals("Jef", olderThen40.get(0).getName());
    }

    @Test
    public void personsCheckIfEveryPeronsIsAtLeast16YearsOld() {
        boolean atLeast16YearsOld = persons.stream()
                .allMatch(person -> person.getAge() >= 16);

        assertTrue(atLeast16YearsOld);
    }

    @Test
    public void personsNamesOfPersonsBetween24And26() {
        String names = persons.stream()
                .filter(person -> person.getAge() > 24 && person.getAge() < 26)
                .map(person -> person.getName())
                .collect(Collectors.joining(", "));

        assertEquals("Arthur, Adam, Sofia, Lotte, Louis, Victor, Gabriel, Rachid", names);
    }

    @Test
    public void personsInAntwerpen() {
        String names = persons.stream()
                .filter(person -> person.getCity().equals("Antwerpen"))
                .map(person -> person.getName())
                .collect(Collectors.joining(", "));

        assertEquals("Jan, Emma, Sarah, Fien, Youssef", names);
    }

    @Test
    public void cities() {
        List<String> cities = persons.stream()
                .map(person -> person.getCity())
                .distinct()
                .toList();

        assertEquals(8, cities.size());
        assertEquals("[Antwerpen, Mechelen, Duffel, Lier, Kontich, Mortsel, Edegem, Hove]", cities.toString());
    }

    @Test
    public void personsByCities() {
        List<City> cities = persons.stream()
                .map(person -> person.getCity())
                .distinct()
                .map(city -> new City(city, persons.stream().filter(person -> person.getCity().equals(city)).toList()))
                .toList();

        System.out.println(cities);

        assertEquals(8, cities.size());
        assertEquals("Antwerpen", cities.get(0).getCity());
        assertEquals(5, cities.get(0).getPersons().size());
        assertEquals("Jan", cities.get(0).getPersons().get(0).getName());
        assertEquals("Emma", cities.get(0).getPersons().get(1).getName());
        assertEquals("Sarah", cities.get(0).getPersons().get(2).getName());
        assertEquals("Fien", cities.get(0).getPersons().get(3).getName());
        assertEquals("Youssef", cities.get(0).getPersons().get(4).getName());
    }

    @Test
    public void personsByCitiesWithGroupingBy() {
        Map<String, List<Person>> cities = persons.stream()
                .collect(Collectors.groupingBy(Person::getCity));

        System.out.println(cities);

        assertEquals(8, cities.size());
        assertEquals(5, cities.get("Antwerpen").size());
        assertEquals("Jan", cities.get("Antwerpen").get(0).getName());
        assertEquals("Emma", cities.get("Antwerpen").get(1).getName());
        assertEquals("Sarah", cities.get("Antwerpen").get(2).getName());
        assertEquals("Fien", cities.get("Antwerpen").get(3).getName());
        assertEquals("Youssef", cities.get("Antwerpen").get(4).getName());
    }

}
