package lr8;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Example4 {

    public static void main(String[] args) {
        try {
            File folder = new File("My");
            folder.mkdir();

            File file1 = new File(folder, "numIsh.txt");
            file1.createNewFile();

            Scanner sc = new Scanner(System.in);

            DataOutputStream writer = new DataOutputStream(
                    new FileOutputStream(file1));

            System.out.print("Сколько вещественных чисел записать в файл? ");
            int count = sc.nextInt();

            System.out.println("Введите числа:");
            for (int i = 0; i < count; i++) {
                writer.writeFloat(sc.nextFloat());
            }

            writer.flush();
            writer.close();

            File file2 = new File(folder, "numRez.txt");
            file2.createNewFile();

            DataInputStream reader = new DataInputStream(
                    new FileInputStream(file1));

            DataOutputStream resultWriter = new DataOutputStream(
                    new FileOutputStream(file2));

            System.out.println("Числа из первого файла:");

            try {
                while (true) {
                    float number = reader.readFloat();
                    resultWriter.writeFloat(number);
                    System.out.println("Число: " + number);
                }
            } catch (EOFException e) {
                System.out.println("End of file");
            }

            resultWriter.flush();
            resultWriter.close();
            reader.close();
            sc.close();

            System.out.println("Файл numIsh.txt: " + file1.getAbsolutePath());
            System.out.println("Файл numRez.txt: " + file2.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}