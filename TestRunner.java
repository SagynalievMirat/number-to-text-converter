import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

/**
 * Читает входные файлы из tests/input, вызывает конвертер
 * и сравнивает результат с файлами из tests/expected с тем же именем.
 */
public class TestRunner {

    private static final Path INPUT_DIR = Path.of("tests", "input");
    private static final Path EXPECTED_DIR = Path.of("tests", "expected");

    public static void main(String[] args) throws IOException {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        List<Path> inputFiles;
        try (Stream<Path> files = Files.list(INPUT_DIR)) {
            inputFiles = files
                    .filter(p -> p.toString().endsWith(".txt"))
                    .sorted()
                    .toList();
        }

        int passed = 0;
        for (Path inputFile : inputFiles) {
            String name = inputFile.getFileName().toString();
            Path expectedFile = EXPECTED_DIR.resolve(name);
            if (runTest(name, inputFile, expectedFile)) {
                passed++;
            }
        }

        System.out.println();
        System.out.println("Пройдено: " + passed + " из " + inputFiles.size());
    }

    private static boolean runTest(String name, Path inputFile, Path expectedFile) throws IOException {
        int number = Integer.parseInt(readFirstLine(inputFile));
        String expected = readFirstLine(expectedFile);
        String actual = NumberToTextConverter.convert(number);

        boolean ok = expected.equals(actual);
        System.out.print((ok ? "PASS  " : "FAIL  ") + name + ": " + number + " -> " + actual);
        if (!ok) {
            System.out.print("   (ожидалось: " + expected + ")");
        }
        System.out.println();
        return ok;
    }

    private static String readFirstLine(Path file) throws IOException {
        return Files.readAllLines(file, StandardCharsets.UTF_8).get(0).trim();
    }
}
