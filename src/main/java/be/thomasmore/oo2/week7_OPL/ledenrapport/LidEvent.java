package be.thomasmore.oo2.week7_OPL.ledenrapport;

public record LidEvent(int jaartal, Lid lidVorigJaar, Lid lidHuidigJaar, LidEventType lidEventType) {

    @Override
    public String toString() {
        return jaartal + " - " +
            switch (lidEventType) {
                case NIEUW -> "Nieuw lid: " + lidHuidigJaar.name();
                case VERHUISD -> lidVorigJaar.name() + " verhuisd van " + lidVorigJaar.address() + " naar " + lidHuidigJaar.address();
                case UITGESCHREVEN -> "Uitgeschreven lid: " + lidVorigJaar.name();
            };
    }
}
