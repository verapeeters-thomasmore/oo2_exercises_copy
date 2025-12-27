package be.thomasmore.oo2.uno.level1;

public enum UNOCard {
    NUM_0("0", 0),
    NUM_1("1", 1),
    NUM_2("2", 2),
    NUM_3("3", 3),
    NUM_4("4", 4),
    NUM_5("5", 5),
    NUM_6("6", 6),
    NUM_7("7", 7),
    NUM_8("8", 8),
    NUM_9("9", 9),
    SKIP("@", 20),
    TURN("&", 20),
    PLUS2("+", 20)
    ;

    private final String code;
    private final int value;

    UNOCard(String code, int value) {
        this.code = code;
        this.value = value;
    }

    public String getCode() {
        return code;
    }
    public int getValue() {
        return value;
    }

    public static UNOCard fromCode(String code) {
        for (UNOCard c : UNOCard.values()) {
            if (c.code.equals(code)) return c;
        }
        throw new IllegalArgumentException("Invalid code: " + code);
    }
}
