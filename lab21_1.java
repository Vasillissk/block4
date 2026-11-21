package block4;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class lab21_1 {
    public static <T> List<T> arrayToList(T[] array) {
        List<T> list = new ArrayList<>();
        for (T element : array) {
            list.add(element);
        }
        return list;
    }

    public static void main(String[] args) {
        String[] stringArray = {"Привет", "Мир", "Java"};
        List<String> stringList = arrayToList(stringArray);
        System.out.println("Список строк: " + stringList);

        Integer[] intArray = {1, 2, 3, 4, 5};
        List<Integer> intList = arrayToList(intArray);
        System.out.println("Список чисел: " + intList);
    }
}
