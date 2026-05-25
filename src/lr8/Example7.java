package lr8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Example7 {

    public static void main(String[] args) {
        BufferedReader reader = null;
        BufferedWriter writer = null;

        try {
            FileWriter fileCreator = new FileWriter("Example7_input.txt");
            fileCreator.write("Первая строка файла\n");
            fileCreator.write("Вторая строка файла\n");
            fileCreator.write("Третья строка файла\n");
            fileCreator.close();

            reader = new BufferedReader(
                    new FileReader("Example7_input.txt"), 1024);

            writer = new BufferedWriter(
                    new FileWriter("Example7_output.txt"));

            int lineCount = 0;
            String line;

            System.out.println("Переписывание информации из одного файла в другой:");

            while ((line = reader.readLine()) != null) {
                lineCount++;

                System.out.println(lineCount + ": " + line);

                writer.write(lineCount + ": " + line);
                writer.newLine();
            }

            System.out.println("Данные записаны в файл Example7_output.txt");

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