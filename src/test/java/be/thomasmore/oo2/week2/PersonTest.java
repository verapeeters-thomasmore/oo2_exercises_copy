package be.thomasmore.oo2.week2;

import org.junit.jupiter.api.Test;

import java.util.List;

import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
//        IntSummaryStatistics summary; //TODO

//        System.out.println(summary.getAverage());
//        assertEquals(23.6, summary.getAverage(), 0.1); //check doubles with delta
//        assertTrue(Math.abs(summary.getAverage() - 23.6) <= 0.1); //meaning of assertEquals with delta
//        assertEquals(23.6, Math.round(summary.getAverage() * 10.0) / 10.0); //another way
    }

    @Test
    public void personsSortByAge() {
//        List<Person> sortedPersons; //TODO

//        System.out.println(sortedPersons);
//
//        assertEquals("Jan", sortedPersons.get(0).getName());
//        assertEquals(16, sortedPersons.get(0).getAge());
//        assertEquals("Maria", sortedPersons.get(1).getName());
//        assertEquals("Jef", sortedPersons.getLast().getName());
//        assertEquals(45, sortedPersons.getLast().getAge());
    }

    @Test
    public void personsAreNamesUnique() {
//        boolean areNamesUnique; // TODO
//        assertEquals(true, areNamesUnique);
    }


    @Test
    public void personsYoungerThen20() {
//        List<Person> youngerThen20; //TODO

//        System.out.println(youngerThen20);
//
//        assertEquals(11, youngerThen20.size());
    }

    @Test
    public void personsOlderThen40() {
//        List<Person> olderThen40; //TODO

//        System.out.println(olderThen40);
//
//        assertEquals(1, olderThen40.size());
//        assertEquals("Jef", olderThen40.get(0).getName());
    }

    @Test
    public void personsCheckIfEveryPeronsIsAtLeast16YearsOld() {
//        boolean atLeast16YearsOld; //TODO

//        assertTrue(atLeast16YearsOld);
    }

    @Test
    public void personsNamesOfPersonsBetween24And26() {
//        String names; //TODO

//        assertEquals("Arthur, Adam, Sofia, Lotte, Louis, Victor, Gabriel, Rachid", names);
    }

    @Test
    public void personsInAntwerpen() {
//        String names; //TODO

//        assertEquals("Jan, Emma, Sarah, Fien, Youssef", names);
    }

    @Test
    public void cities() {
//        List<String> cities; //TODO

//        assertEquals(8, cities.size());
//        assertEquals("[Antwerpen, Mechelen, Duffel, Lier, Kontich, Mortsel, Edegem, Hove]", cities.toString());
    }

    @Test
    public void personsByCities() {
//        List<City> cities; //TODO

//        System.out.println(cities);
//
//        assertEquals(8, cities.size());
//        assertEquals("Antwerpen", cities.get(0).getCity());
//        assertEquals(5, cities.get(0).getPersons().size());
//        assertEquals("Jan", cities.get(0).getPersons().get(0).getName());
//        assertEquals("Emma", cities.get(0).getPersons().get(1).getName());
//        assertEquals("Sarah", cities.get(0).getPersons().get(2).getName());
//        assertEquals("Fien", cities.get(0).getPersons().get(3).getName());
//        assertEquals("Youssef", cities.get(0).getPersons().get(4).getName());
    }

    @Test
    public void personsByCitiesWithGroupingBy() {
//        Map<String, List<Person>> cities; //TODO

//        System.out.println(cities);
//
//        assertEquals(8, cities.size());
//        assertEquals(5, cities.get("Antwerpen").size());
//        assertEquals("Jan", cities.get("Antwerpen").get(0).getName());
//        assertEquals("Emma", cities.get("Antwerpen").get(1).getName());
//        assertEquals("Sarah", cities.get("Antwerpen").get(2).getName());
//        assertEquals("Fien", cities.get("Antwerpen").get(3).getName());
//        assertEquals("Youssef", cities.get("Antwerpen").get(4).getName());
    }

}
