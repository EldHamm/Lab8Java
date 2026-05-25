package lr8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class Example9 {

    public static void main(String[] args) {
        BufferedReader reader = null;
        BufferedWriter writer = null;

        try {
            BufferedWriter fileCreator = new BufferedWriter(
                    new OutputStreamWriter(
                            new FileOutputStream("Example9_input.txt"),
                            StandardCharsets.UTF_8));

            fileCreator.write("Первая строка текста");
            fileCreator.newLine();
            fileCreator.write("Вторая строка текста");
            fileCreator.newLine();
            fileCreator.write("Третья строка текста");
            fileCreator.newLine();
            fileCreator.close();

            reader = new BufferedReader(
                    new InputStreamReader(
                            new FileInputStream("Example9_input.txt"),
                            StandardCharsets.UTF_8));

            writer = new BufferedWriter(
                    new OutputStreamWriter(
                            new FileOutputStream("Example9_output.txt"),
                            StandardCharsets.UTF_8));

            int lineCount = 0;
            String line;

            System.out.println("Чтение из одного файла и запись в другой с нужной кодировкой:");

            while ((line = reader.readLine()) != null) {
                lineCount++;

                System.out.println(lineCount + ": " + line);

                writer.write(lineCount + ": " + line);
                writer.newLine();
            }

            System.out.println("Данные записаны в файл Example9_output.txt");

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());

        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }

                if (writer != null) {
                    writer.flush();
                    writer.close();
                }

            } catch (IOException e) {
                System.out.println("Ошибка закрытия файла: " + e.getMessage());
            }
        }
    }
}