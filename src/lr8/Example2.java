package lr8;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class Example2 {

    public static void readAllByByte(InputStream in) throws IOException {
        int oneByte;

        while ((oneByte = in.read()) != -1) {
            System.out.print((char) oneByte);
        }

        System.out.println();
        System.out.println("end");
    }

    public static void main(String[] args) {
        try {
            String fileName = "Example2.txt";

            FileOutputStream fileOut = new FileOutputStream(fileName);
            fileOut.write("Text from file".getBytes());
            fileOut.close();

            System.out.println("Чтение из файла:");
            InputStream inFile = new FileInputStream(fileName);
            readAllByByte(inFile);
            inFile.close();

            System.out.println();
            System.out.println("Чтение из интернет-страницы:");
            try {
                InputStream inUrl = new URL("https://example.com").openStream();
                readAllByByte(inUrl);
                inUrl.close();
            } catch (IOException e) {
                System.out.println("Интернет-страница недоступна");
            }

            System.out.println();
            System.out.println("Чтение из массива byte:");
            byte[] array = {74, 97, 118, 97};
            InputStream inArray = new ByteArrayInputStream(array);
            readAllByByte(inArray);
            inArray.close();

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}