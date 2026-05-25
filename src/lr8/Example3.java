package lr8;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

public class Example3 {

    public static void readAllByArray(InputStream in) throws IOException {
        byte[] buffer = new byte[5];

        while (true) {
            int count = in.read(buffer);

            if (count != -1) {
                System.out.println("Количество = " + count
                        + ", buffer = " + Arrays.toString(buffer)
                        + ", str = " + new String(buffer, 0, count));
            } else {
                break;
            }
        }
    }

    public static void main(String[] args) {
        String fileName = "Example3.txt";

        try {
            FileOutputStream fileOut = new FileOutputStream(fileName);
            fileOut.write("Java file input output".getBytes());
            fileOut.close();

            InputStream inFile = new FileInputStream(fileName);
            readAllByArray(inFile);
            inFile.close();

        } catch (IOException e) {
            System.out.println("Ошибка открытия-закрытия файла: " + e.getMessage());
        }
    }
}