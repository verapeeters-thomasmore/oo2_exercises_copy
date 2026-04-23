package be.thomasmore.oo2.test2i_OPL;

import org.junit.jupiter.api.Test;

import static be.thomasmore.oo2.test2i_OPL.FactoryLocation.*;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PersonLocationValidatorTest {

    PersonLocationValidator personLocationValidator = new PersonLocationValidator();

    @Test
    void isAllowed() {
        assertTrue(personLocationValidator.isAllowed(createTask(KITCHEN, "XX000")));
        assertTrue(personLocationValidator.isAllowed(createTask(LOADINGDOCK, "XX000")));
        assertTrue(personLocationValidator.isAllowed(createTask(OFFICE, "XX000")));
        assertFalse(personLocationValidator.isAllowed(createTask(SERVERROOM, "XX400")));
        assertTrue(personLocationValidator.isAllowed(createTask(SERVERROOM, "XX401")));
        assertFalse(personLocationValidator.isAllowed(createTask(MACHINEROOM, "XX100")));
        assertTrue(personLocationValidator.isAllowed(createTask(MACHINEROOM, "XX101")));
        assertFalse(personLocationValidator.isAllowed(createTask(ASSEMBLYLINE, "XX100")));
        assertTrue(personLocationValidator.isAllowed(createTask(ASSEMBLYLINE, "XX101")));
        assertFalse(personLocationValidator.isAllowed(createTask(CHEMICALSTORAGE, "XX700")));
        assertTrue(personLocationValidator.isAllowed(createTask(CHEMICALSTORAGE, "XX701")));
        assertFalse(personLocationValidator.isAllowed(createTask(LABORATORY, "XX700")));
        assertTrue(personLocationValidator.isAllowed(createTask(LABORATORY, "XX701")));
    }

    private MaintenanceTask createTask(FactoryLocation factoryLocation, String personCode) {
        return new MaintenanceTask(123L, factoryLocation, personCode, "Whatever", false);
    }
}