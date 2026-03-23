package be.thomasmore.oo2.week7_OPL;

public enum CodeNumber {
    A('0'), B('1'), C('2'), D('3'), E('4'), F('5'), G('6'), H('7'), I('8'), J('9');

    Character numChar;

    CodeNumber(char numChar) {
        this.numChar = numChar;
    }

    public static CodeNumber fromChar(char code) {
        return switch (code) {
            case 'A' -> A;
            case 'B' -> B;
            case 'C' -> C;
            case 'D' -> D;
            case 'E' -> E;
            case 'F' -> F;
            case 'G' -> G;
            case 'H' -> H;
            case 'I' -> I;
            case 'J' -> J;
            default -> throw new IllegalArgumentException("Invalid code: " + code);
        };
    }

    public char toDigitChar() {
        return numChar;
    }
}
