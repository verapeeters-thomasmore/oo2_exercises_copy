package be.thomasmore.oo2.week7_OPL.ledenrapport;

import java.time.LocalDate;
import java.util.Objects;

public record Lid(String name, String address, String phonenumber, LocalDate birthdate) {

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Lid lid)) return false;
        return Objects.equals(name, lid.name) && Objects.equals(birthdate, lid.birthdate);
    }

}
