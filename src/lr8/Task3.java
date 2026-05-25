package lr8;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Task3 {

    public static void main(String[] args) {
        Path inputFile = Path.of("Task3_input.txt");
        Path outputFile = Path.of("Task3_output.txt");

        try {
            PrintWriter inputWriter = new PrintWriter(
                    Files.newBufferedWriter(inputFile, StandardCharsets.UTF_8));

            inputWriter.println("Мороз и солнце день чудесный");
            inputWriter.println("Еще ты дремлешь друг прелестный");
            inputWriter.println("Пора красавица проснись");
            inputWriter.close();

            BufferedReader reader = Files.newBufferedReader(inputFile, StandardCharsets.UTF_8);
            PrintWriter outputWriter = new PrintWriter(
                    Files.newBufferedWriter(outputFile, StandardCharsets.UTF_8));

            String vowels = "аеёиоуыэюяАЕЁИОУЫЭЮЯ";
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                String[] words = line.split("[\\s,.;:!?—-]+");
                int count = 0;

                outputWriter.println("Строка " + lineNumber + ":");

                for (String word : words) {
                    if (word.length() > 0) {
                        char firstChar = word.charAt(0);

                        if (Character.isLetter(firstChar) && vowels.indexOf(firstChar) == -1) {
                            outputWriter.println(word);
                            count++;
                        }
                    }
                }

                outputWriter.println("Количество выбранных слов: " + count);
                outputWriter.println();
            }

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