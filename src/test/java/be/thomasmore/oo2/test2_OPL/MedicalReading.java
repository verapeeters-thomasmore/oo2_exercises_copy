package be.thomasmore.oo2.test2_OPL;

import java.util.Objects;

public record MedicalReading(
        String patientId,
        int heartRate,
        double temperature,
        String ward,
        UrgencyLevel urgency
) {
    /**
     * Compact constructor voor validatie van medische grenswaarden.
     *
     * @throws IllegalArgumentException als de waarden buiten het fysiologisch mogelijke bereik liggen.
     */
    public MedicalReading {
        if (heartRate < 0 || heartRate > 250) {
            throw new IllegalArgumentException("Hartslag moet tussen 0 en 250 BPM liggen. Ontvangen: " + heartRate);
        }

        if (temperature < 30.0 || temperature > 45.0) {
            throw new IllegalArgumentException("Temperatuur moet tussen 30.0 en 45.0 graden Celsius liggen. Ontvangen: " + temperature);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MedicalReading that)) return false;
        return Objects.equals(patientId, that.patientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(patientId);
    }
}