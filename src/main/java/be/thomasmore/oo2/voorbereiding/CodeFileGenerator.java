package be.thomasmore.oo2.voorbereiding;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class CodeFileGenerator {

    private static final String FILE_PATH = "codes.txt";
    private static final int TOTAL_LINES = 100;
    private static final int MAX_CODES_PER_LINE = 5;

    public static void main(String[] args) {
        generateCodeFile();
    }

    public static void generateCodeFile() {
        Random random = new Random();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (int lineIndex = 0; lineIndex < TOTAL_LINES; lineIndex++) {
                int lineTotal = 0;
                StringBuilder lineBuilder = new StringBuilder();

                for (int codeIndex = 0; codeIndex < random.nextInt(MAX_CODES_PER_LINE)+2; codeIndex++) {
                    // Genereer getal tussen -99999 en 99999
                    int number = random.nextInt(199999) - 99999;
                    lineTotal += number;

                    lineBuilder.append(convertToEncodedString(number));
                    lineBuilder.append(" ");
                }

                // Voeg het totaal toe aan de lijn
                lineBuilder.append("{").append(lineTotal).append("}");
                
                writer.write(lineBuilder.toString());
                writer.newLine();
            }
            System.out.println("Bestand succesvol aangemaakt in: " + FILE_PATH);
        } catch (IOException e) {
            System.err.println("Fout bij het schrijven naar bestand: " + e.getMessage());
        }
    }

    private static String convertToEncodedString(int number) {
        String absoluteValueString = String.valueOf(Math.abs(number));
        StringBuilder encodedDigits = new StringBuilder();

        for (char digit : absoluteValueString.toCharArray()) {
            // Mapping: 0=A, 1=B, ..., 9=J
            char encodedChar = (char) (digit - '0' + 'A');
            encodedDigits.append(encodedChar);
        }

        if (number < 0) {
            return "<" + encodedDigits + ">";
        } else {
            return "[" + encodedDigits + "]";
        }
    }
}