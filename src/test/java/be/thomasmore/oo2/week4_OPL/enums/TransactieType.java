package be.thomasmore.oo2.week4_OPL.enums;

public enum TransactieType {
    OPNEMEN {
        @Override
        public double voerTransactieUit(double huidigSaldo, double bedrag) {
            if (huidigSaldo >= bedrag)
                return huidigSaldo - bedrag;
            return huidigSaldo;
        }
    },
    STORTEN {
        @Override
        public double voerTransactieUit(double huidigSaldo, double bedrag) {
            return huidigSaldo + bedrag;
        }
    };

    public abstract double voerTransactieUit(double huidigSaldo, double bedrag);

}
