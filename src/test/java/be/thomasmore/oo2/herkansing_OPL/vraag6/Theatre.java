package be.thomasmore.oo2.herkansing_OPL.vraag6;

import java.util.List;

public class Theatre {
    private final List<CinemaSeat> seats;

    public Theatre(List<CinemaSeat> seats) {
        this.seats = seats;
    }

    public double calculateAveragePriceOfAvailableSeatsInRow(int rowNumber) {
        return seats.stream()
                .filter(s -> s.row() == rowNumber && !s.isBooked())
                .mapToDouble(CinemaSeat::price)
                .average()
                .orElse(0);
    }
}
