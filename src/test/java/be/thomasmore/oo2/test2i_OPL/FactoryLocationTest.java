package be.thomasmore.oo2.test2i_OPL;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FactoryLocationTest {

    @Test
    void isSafeWithoutMask() {
        assertTrue(FactoryLocation.KITCHEN.isSafeWithoutMask());
        assertTrue(FactoryLocation.ASSEMBLYLINE.isSafeWithoutMask());
        assertFalse(FactoryLocation.CHEMICALSTORAGE.isSafeWithoutMask());
        assertTrue(FactoryLocation.OFFICE.isSafeWithoutMask());
        assertFalse(FactoryLocation.MACHINEROOM.isSafeWithoutMask());
    }

    @Test
    void findByRoomCode() {
        assertEquals(FactoryLocation.CHEMICALSTORAGE, FactoryLocation.findByRoomCode("CHS"));
        assertEquals(FactoryLocation.LABORATORY, FactoryLocation.findByRoomCode("LAB"));
        assertEquals(FactoryLocation.KITCHEN, FactoryLocation.findByRoomCode("KIT"));
        assertEquals(FactoryLocation.ASSEMBLYLINE, FactoryLocation.findByRoomCode("ASM"));
        assertEquals(FactoryLocation.MACHINEROOM, FactoryLocation.findByRoomCode("MAC"));
        assertEquals(FactoryLocation.OFFICE, FactoryLocation.findByRoomCode("OFF"));
        assertEquals(FactoryLocation.LOADINGDOCK, FactoryLocation.findByRoomCode("LDC"));
        assertEquals(FactoryLocation.SERVERROOM, FactoryLocation.findByRoomCode("SRV"));
    }

    @Test
    void findByRoomCode_unknownCode() {
        IllegalArgumentException e = assertThrows(
                IllegalArgumentException.class,
                () -> FactoryLocation.findByRoomCode("ABC"));
        assertEquals("Code ABC is not known", e.getMessage());
    }
}