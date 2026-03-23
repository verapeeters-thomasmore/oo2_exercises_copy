package be.thomasmore.oo2.week7_OPL;

import be.thomasmore.oo2.utilities.FileUtils;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CodeKrakerTest {
    @Test
    void findIncorrectCodes() {
        List<String> list = FileUtils.readAllLinesFromResource("week7/codes.txt");

        List<CodeLine> incorrectCodeLines = list.stream()
                .map(this::mapToCodeLine)
                .peek(System.out::println)
                .filter(codeLine -> !codeLine.isCorrect())
                .toList();

        assertEquals(5, incorrectCodeLines.size());
    }

    private CodeLine mapToCodeLine(String codeLineText) {
        return CodeLine.fromText(codeLineText);
    }
}
