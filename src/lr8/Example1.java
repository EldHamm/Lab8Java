package lr8;

import java.io.File;
import java.io.IOException;

public class Example1 {

    public static void main(String[] args) {
        try {
            File file1 = new File("MyFile1.txt");

            if (file1.createNewFile()) {
                System.out.println("Файл MyFile1.txt создан");
            } else {
                System.out.println("Файл MyFile1.txt уже существует");
            }

            System.out.println("Полный путь 1: " + file1.getAbsolutePath());

            File folder = new File("files");
            if (folder.mkdir()) {
                System.out.println("Папка files создана");
            } else {
                System.out.println("Папка files уже существует");
            }

            File file2 = new File(folder, "MyFile2.txt");

            if (file2.createNewFile()) {
                System.out.println("Файл MyFile2.txt создан в папке files");
            } else {
                System.out.println("Файл MyFile2.txt уже существует");
            }

            System.out.println("Полный путь 2: " + file2.getAbsolutePath());

            File folders = new File("files/Folder1/Folder2/Folder3");

            if (folders.mkdirs()) {
                System.out.println("Вложенные папки созданы");
            } else {
                System.out.println("Вложенные папки уже существуют");
            }

            System.out.println("Полный путь 3: " + folders.getAbsolutePath());

        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}