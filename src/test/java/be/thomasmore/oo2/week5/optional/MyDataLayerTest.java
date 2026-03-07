package be.thomasmore.oo2.week5.optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MyDataLayerTest {
    @Test
    public void getPersonByIdExistsV1() {
        MyDataLayerV1 myDataLayerV1 = new MyDataLayerV1();
        long id = 1L;
        MyDataLayerV1.Person personById1 = myDataLayerV1.getPersonById(id);
        assertEquals(1L, personById1.id());

    }

    @Test
    public void getPersonByIdUnknownV1() {
        MyDataLayerV1 myDataLayerV1 = new MyDataLayerV1();
        long id = 77L;
//        MyDataLayerV1.Person personById1 = myDataLayerV1.getPersonById(id);
// crash!! - but that is intentionally. if this happens it is probably a development error so we want to know that
//        assertEquals(77L, personById1.id());
    }

    @Test
    public void findPersonByNameExistsV1() {
        MyDataLayerV1 myDataLayerV1 = new MyDataLayerV1();
        String name = "John Doe";
        MyDataLayerV1.Person personByNameJohnDoe = myDataLayerV1.findPersonByName(name);
        assertEquals(1L, personByNameJohnDoe.id());
    }

    @Test
    public void findPersonByNameUnknownV1() {
        MyDataLayerV1 myDataLayerV1 = new MyDataLayerV1();
        String name = "UNKNOWN";
        MyDataLayerV1.Person personByNameUnknown = myDataLayerV1.findPersonByName(name);
//        assertEquals(1L, personByNameUnknown.id());
// crash!! but searching for something unknown is a valid option, so we have to take this option into account
    }

    @Test
    public void findPersonByNameUnknownCorrectUsageV1() {
        MyDataLayerV1 myDataLayerV1 = new MyDataLayerV1();
        String name = "UNKNOWN";
        MyDataLayerV1.Person personByNameUnknown = myDataLayerV1.findPersonByName(name);
        if (personByNameUnknown != null) {
            // if you call the function and forget the if you WILL have a problem...  
            assertEquals(1L, personByNameUnknown.id());
        }
    }

    @Test
    public void findPersonByNameUnknownCorrectUsageV2() {
        MyDataLayerV2 myDataLayerV2 = new MyDataLayerV2();
        String name = "UNKNOWN";
        Optional<MyDataLayerV2.Person> personByNameUnknown = myDataLayerV2.findPersonByName(name);
        if (personByNameUnknown.isPresent()) {
            assertEquals(1L, personByNameUnknown.get().id());
        }
    }

    @Test
    public void findPersonByNameUnknownCorrectUsageShorterV2() {
        MyDataLayerV2 myDataLayerV2 = new MyDataLayerV2();
        String name = "UNKNOWN";
        Optional<MyDataLayerV2.Person> personByNameUnknown = myDataLayerV2.findPersonByName(name);
        personByNameUnknown.ifPresent(person -> assertEquals(1L, person.id()));
    }
}
