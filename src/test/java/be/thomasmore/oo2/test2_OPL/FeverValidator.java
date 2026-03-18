package be.thomasmore.oo2.test2_OPL;

public class FeverValidator implements DataValidator<MedicalReading> {
    @Override
    public boolean isValid(MedicalReading medicalReading) {
        return medicalReading.temperature() < 38;
    }
}
