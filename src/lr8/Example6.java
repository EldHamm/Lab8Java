package lr8;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Example6 {

    public static void main(String[] args) {
        FileReader reader = null;
        FileWriter writer = null;

        try {
            FileWriter fileCreator = new FileWriter("Example6_input.txt");
            fileCreator.write("Java file reader and writer\n");
            fileCreator.write("Работа с символьными потоками\n");
            fileCreator.close();

            reader = new FileReader("Example6_input.txt");
            writer = new FileWriter("Example6_output.txt");

            int oneSymbol;

            System.out.println("Данные из исходного файла:");

            while ((oneSymbol = reader.read()) != -1) {
                writer.write((char) oneSymbol);
                System.out.print((char) oneSymbol);
            }

            System.out.println();
            System.out.println("Данные переписаны в файл Example6_output.txt");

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
}