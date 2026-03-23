package be.thomasmore.oo2.week7_OPL;

import java.util.List;

public record CodeLine(List<String> codedNumbers, List<Integer> parsedNumbers, Integer expectedTotal) {
    public static CodeLine fromText(String codeLineText) {
        String[] parts = codeLineText.split(" ");
        List<String> codedNumbers = List.of(parts).subList(0, parts.length - 1);
        return new CodeLine(
                codedNumbers,
                parseCodedNumbers(codedNumbers),
                parseCodedNumber(parts[parts.length-1]));
    }

    private static Integer parseCodedNumber(String part) {
        char firstChar = part.charAt(0);
        String codeString = part.substring(1, part.length()-1);
        String numberString;
        if (firstChar == '{')
            numberString = codeString;
        else
            numberString = mapToNumberString(codeString);
        return Integer.parseInt(numberString) * (firstChar == '<' ? 1 : -1);
    }

    private static String mapToNumberString(String codeString) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < codeString.length(); i++) {
            CodeNumber codeNumber = CodeNumber.fromChar(codeString.charAt(i));
            sb.append(codeNumber.toDigitChar());
        }
        return sb.toString();
    }

    private static List<Integer> parseCodedNumbers(List<String> codedNumbers) {
        return codedNumbers.stream().map(CodeLine::parseCodedNumber).toList();
    }

    public boolean isCorrect() {
        return parsedNumbers.stream().reduce(0, Integer::sum).equals(expectedTotal);
    }
}
