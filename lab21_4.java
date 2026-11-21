package block4;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class lab21_4 {
    public static void printFiles(String path) {
        File directory = new File(path);

        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Каталог не найден!");
            return;
        }

        File[] files = directory.listFiles();

        if (files == null || files.length == 0) {
            System.out.println("Каталог пуст.");
            return;
        }

        List<File> fileList = new ArrayList<>();
        for (File file : files) {
            fileList.add(file);
        }

        System.out.println("Первые 5 элементов в " + path + ":");
        int limit = Math.min(5, fileList.size());
        for (int i = 0; i < limit; i++) {
            System.out.println(fileList.get(i).getName());
        }
    }

    public static void main(String[] args) {
        String path = "C:\\Users\\Mi\\IdeaProjects";
        printFiles(path);
    }
}
