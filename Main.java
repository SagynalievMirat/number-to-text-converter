import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));

        Scanner scanner = new Scanner(System.in);
        System.out.println("Number to Text Converter (кыргызча)");
        System.out.println("Введите число от 0 до 1000000 или 'q' для выхода.");

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("q")) {
                break;
            }
            processInput(input);
        }

        System.out.println("Программа завершена.");
        scanner.close();
    }


    private static void processInput(String input) {
        try {
            int number = Integer.parseInt(input);
            System.out.println(NumberToTextConverter.convert(number));
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите целое число.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
