package be.thomasmore.oo2.week2_OPL;

import java.util.ArrayList;
import java.util.List;

public class City {
    private String city;
    private List<Person> persons;

    public City(String city) {
        this.city = city;
        this.persons = new ArrayList<>();
    }
    public City(String city, List<Person> persons) {
        this.city = city;
        this.persons = persons;
    }

    public void addPerson(Person person) {
        this.persons.add(person);
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<Person> getPersons() {
        return persons;
    }

    public void setPersons(List<Person> persons) {
        this.persons = persons;
    }

    @Override
    public String toString() {
        return "Cities{" +
                "city='" + city + '\'' +
                ", persons=" + persons +
                '}';
    }
}
