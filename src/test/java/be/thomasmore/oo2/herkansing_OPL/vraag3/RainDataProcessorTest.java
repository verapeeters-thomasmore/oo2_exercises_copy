package be.thomasmore.oo2.herkansing_OPL.vraag3;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RainDataProcessorTest {
    RainDataProcessor rainDataProcessor = new RainDataProcessor();

    @Test
    void getRainyWeekDays() {
        List<LocalDate> result = rainDataProcessor.getRainyWeekDays("herkansing/raindata_test.csv", "ANT");

        assertEquals(3, result.size());
        assertEquals(LocalDate.of(2024, 3, 1), result.get(0));
        assertEquals(LocalDate.of(2024, 3, 4), result.get(1));
        assertEquals(LocalDate.of(2024, 3, 7), result.get(2));
    }
}