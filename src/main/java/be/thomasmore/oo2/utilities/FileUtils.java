package be.thomasmore.oo2.utilities;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.function.Function;

public class FileUtils {

    public static List<String> readAllLinesFromResource(String resourcePath) {
        var resource = FileUtils.class.getClassLoader().getResource(resourcePath);
        if (resource == null) {
            throw new RuntimeException("Resource not found");
        }
        try {
            return Files.readAllLines(Paths.get(resource.toURI()));
        } catch (IOException | URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    public static <T> List<T> readAndMapCSV(String resourcePath, Function<String[], T> mappingLogic) {
        final List<T> outputList;
        List<String> stringList = readAllLinesFromResource(resourcePath);
        outputList = stringList.stream()
                .skip(1)
                .map(line -> line.split(";"))
                .map(mappingLogic)
                .toList();
        return outputList;
    }
}
