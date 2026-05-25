package lr8;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class Example5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Введите имя файла: ");
            String fileName = sc.nextLine();

            File file = new File(fileName);

            if (file.createNewFile()) {
                System.out.println("Файл создан");
            } else {
                System.out.println("Файл уже существует");
            }

            System.out.println("Полный путь файла: " + file.getAbsolutePath());

            System.out.print("Введите количество строк для записи в файл: ");
            int count = sc.nextInt();
            sc.nextLine();

            DataOutputStream writer = new DataOutputStream(
                    new FileOutputStream(file));

            for (int i = 0; i < count; i++) {
                System.out.print("Введите строку для записи в файл: ");
                String text = sc.nextLine();
                writer.writeUTF(text);
            }

            writer.flush();
            writer.close();

            System.out.println();
            System.out.println("Чтение данных из созданного файла:");

            DataInputStream reader = new DataInputStream(
                    new FileInputStream(file));

            try {
                while (true) {
                    System.out.println(reader.readUTF());
                }
            } catch (EOFException e) {
                System.out.println("End of file");
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        sc.close();
    }
}