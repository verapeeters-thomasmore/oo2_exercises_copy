package be.thomasmore.oo2.herkansing.vraag5;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TheatreTest {
/*
    // --- calculateAveragePriceOfAvailableSeatsInRow ---

    @Test
    void averagePrice_allSeatsAvailableInRow_returnsAverage() {
        Theatre theatre = new Theatre(List.of(
                new CinemaSeat(1, 1, 10.0, false),
                new CinemaSeat(1, 2, 20.0, false),
                new CinemaSeat(1, 3, 30.0, false)
        ));
        assertEquals(20.0, theatre.calculateAveragePriceOfAvailableSeatsInRow(1));
    }

    @Test
    void averagePrice_someSeatsBooked_onlyCountsAvailable() {
        Theatre theatre = new Theatre(List.of(
                new CinemaSeat(1, 1, 10.0, true),   // booked – excluded
                new CinemaSeat(1, 2, 20.0, false),
                new CinemaSeat(1, 3, 30.0, false)
        ));
        assertEquals(25.0, theatre.calculateAveragePriceOfAvailableSeatsInRow(1));
    }

    @Test
    void averagePrice_allSeatsBooked_returnsZero() {
        Theatre theatre = new Theatre(List.of(
                new CinemaSeat(1, 1, 10.0, true),
                new CinemaSeat(1, 2, 20.0, true)
        ));
        assertEquals(0.0, theatre.calculateAveragePriceOfAvailableSeatsInRow(1));
    }

    @Test
    void averagePrice_noSeatsInRow_returnsZero() {
        Theatre theatre = new Theatre(List.of(
                new CinemaSeat(2, 1, 15.0, false)
        ));
        assertEquals(0.0, theatre.calculateAveragePriceOfAvailableSeatsInRow(1));
    }

    @Test
    void averagePrice_emptyTheatre_returnsZero() {
        Theatre theatre = new Theatre(List.of());
        assertEquals(0.0, theatre.calculateAveragePriceOfAvailableSeatsInRow(1));
    }

    @Test
    void averagePrice_onlyCountsRequestedRow_ignoresOtherRows() {
        Theatre theatre = new Theatre(List.of(
                new CinemaSeat(1, 1, 100.0, false),  // row 1 – should be ignored
                new CinemaSeat(2, 1,  10.0, false),
                new CinemaSeat(2, 2,  20.0, false)
        ));
        assertEquals(15.0, theatre.calculateAveragePriceOfAvailableSeatsInRow(2));
    }

    @Test
    void averagePrice_singleAvailableSeat_returnsThatPrice() {
        Theatre theatre = new Theatre(List.of(
                new CinemaSeat(3, 1, 42.0, false)
        ));
        assertEquals(42.0, theatre.calculateAveragePriceOfAvailableSeatsInRow(3));
    }

 */
}
