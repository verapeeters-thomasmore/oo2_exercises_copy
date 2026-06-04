package be.thomasmore.oo2.herkansing_OPL.vraag3;

import java.time.LocalDate;
import java.util.List;

public record RainData (LocalDate date, String provinceCode, List<Double> readings) {
}
