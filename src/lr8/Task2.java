package lr8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {
        Path inputFile = Path.of("Task2_input.txt");
        Path outputFile = Path.of("Task2_output.txt");

        try {
            PrintWriter inputWriter = new PrintWriter(
                    Files.newBufferedWriter(inputFile, StandardCharsets.UTF_8));

            inputWriter.println("Первая строка исходного файла");
            inputWriter.println("Вторая строка исходного файла");
            inputWriter.println("4.5 -2.1 0.0 7.8 -9.3");
            inputWriter.close();

            BufferedReader reader = Files.newBufferedReader(inputFile, StandardCharsets.UTF_8);
            PrintWriter outputWriter = new PrintWriter(
                    Files.newBufferedWriter(outputFile, StandardCharsets.UTF_8));

            String firstLine = reader.readLine();
            String secondLine = reader.readLine();

            outputWriter.println("Вторая строка:");
            outputWriter.println(secondLine);

            outputWriter.println("Положительные числа:");

            Scanner scanner = new Scanner(reader);
            scanner.useLocale(Locale.US);

            while (scanner.hasNextDouble()) {
                double number = scanner.nextDouble();

                if (number > 0) {
                    outputWriter.println(number);
                }
            }

            scanner.close();
            reader.close();
            outputWriter.close();

            System.out.println("Исходный файл создан: " + inputFile.toAbsolutePath());
            System.out.println("Результирующий файл создан: " + outputFile.toAbsolutePath());
            System.out.println();

            System.out.println("Содержимое исходного файла:");
            Files.lines(inputFile, StandardCharsets.UTF_8).forEach(System.out::println);

            System.out.println();
            System.out.println("Содержимое результирующего файла:");
            Files.lines(outputFile, StandardCharsets.UTF_8).forEach(System.out::println);

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}