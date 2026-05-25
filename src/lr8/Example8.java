package lr8;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class Example8 {

    public static void readAllByChar(Reader reader) throws IOException {
        int oneSymbol;

        while ((oneSymbol = reader.read()) != -1) {
            System.out.print((char) oneSymbol);
        }

        System.out.println();
        System.out.println("конец");
    }

    public static void main(String[] args) {
        try {
            String fileName = "Example8_input.txt";

            OutputStreamWriter fileWriter = new OutputStreamWriter(
                    new FileOutputStream(fileName), StandardCharsets.UTF_8);

            fileWriter.write("Текст из файла\n");
            fileWriter.write("Преобразование байтового потока в символьный\n");
            fileWriter.close();

            System.out.println("Чтение из файла через InputStreamReader:");
            InputStream inFile = new FileInputStream(fileName);
            Reader readerFile = new InputStreamReader(inFile, StandardCharsets.UTF_8);
            readAllByChar(readerFile);
            readerFile.close();
            inFile.close();

            System.out.println();
            System.out.println("Чтение из интернет-страницы через InputStreamReader:");

            try {
                InputStream inUrl = new URL("https://example.com").openStream();
                Reader readerUrl = new InputStreamReader(inUrl, StandardCharsets.UTF_8);
                readAllByChar(readerUrl);
                readerUrl.close();
                inUrl.close();
            } catch (IOException e) {
                System.out.println("Интернет-страница недоступна");
            }

            System.out.println();
            System.out.println("Чтение из массива byte через InputStreamReader:");

            byte[] array = "Java IO".getBytes(StandardCharsets.UTF_8);
            InputStream inArray = new ByteArrayInputStream(array);
            Reader readerArray = new InputStreamReader(inArray, StandardCharsets.UTF_8);
            readAllByChar(readerArray);
            readerArray.close();
            inArray.close();

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}