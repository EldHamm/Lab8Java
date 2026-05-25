package lr8;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class Example10 {

    public static void main(String[] args) {
        BufferedReader reader = null;
        PrintWriter writer = null;

        try {
            PrintWriter fileCreator = new PrintWriter(
                    "Example10_input.txt", "UTF-8");

            fileCreator.println("Первая строка для PrintWriter");
            fileCreator.println("Вторая строка для PrintWriter");
            fileCreator.println("Третья строка для PrintWriter");
            fileCreator.close();

            reader = new BufferedReader(
                    new InputStreamReader(
                            new FileInputStream("Example10_input.txt"),
                            StandardCharsets.UTF_8));

            writer = new PrintWriter(
                    new OutputStreamWriterWithCharset(
                            new FileOutputStream("Example10_output.txt")));

            int lineCount = 0;
            String line;

            System.out.println("Чтение из файла и вывод через PrintWriter:");

            while ((line = reader.readLine()) != null) {
                lineCount++;

                System.out.println(lineCount + ": " + line);
                writer.println(lineCount + ": " + line);
            }

            writer.flush();

            System.out.println("Данные записаны в файл Example10_output.txt");

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());

        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }

                if (writer != null) {
                    writer.close();
                }

            } catch (IOException e) {
                System.out.println("Ошибка закрытия файла: " + e.getMessage());
            }
        }
    }

    static class OutputStreamWriterWithCharset extends java.io.OutputStreamWriter {
        OutputStreamWriterWithCharset(FileOutputStream out) {
            super(out, StandardCharsets.UTF_8);
        }
    }
}