package be.thomasmore.oo2.week2;

import be.thomasmore.oo2.week2_OPL.Person;

import java.util.ArrayList;
import java.util.List;

public class City {
    private String city;
    private List<be.thomasmore.oo2.week2_OPL.Person> persons;

    public City(String city) {
        this.city = city;
        this.persons = new ArrayList<>();
    }
    public City(String city, List<be.thomasmore.oo2.week2_OPL.Person> persons) {
        this.city = city;
        this.persons = persons;
    }

    public void addPerson(be.thomasmore.oo2.week2_OPL.Person person) {
        this.persons.add(person);
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<be.thomasmore.oo2.week2_OPL.Person> getPersons() {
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
