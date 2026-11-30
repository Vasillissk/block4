package block4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class lab18 {

    public static void main(String[] args) {
        System.out.println("Задание 1");
        task1();

        System.out.println("Задание 2, 3, 4");
        task2_3_4();
    }

    //1 Деление на ноль
    public static void task1() {
        System.out.println("Попытка 1: Целочисленное деление на ноль (2 / 0)");
        try {
            System.out.println(2 / 0); // ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Поймано исключение: Деление на ноль!");
        }

        System.out.println("Попытка 2: Дробное деление на ноль (2.0 / 0.0)");
        // деление дробных чисел на ноль дает бесконечность
        System.out.println(2.0 / 0.0);
    }

    // 2, 3 и 4: Ввод с клавиатуры, общий catch и finally
    public static void task2_3_4() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        String intString = myScanner.next();

        try {
            int i = Integer.parseInt(intString);
            System.out.println("Результат: 2 / " + i + " = " + (2 / i));

        }
        // 2: Ловим конкретные ошибки
        catch (NumberFormatException e) {
            System.out.println("Ошибка: ввели не целое число (NumberFormatException)");
        }
        catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль (ArithmeticException)");
        }
        catch (Exception e) {
            System.out.println("Поймано какое-то другое общее исключение: ");
        }
        // 4: Блок finally
        finally {
            System.out.println("Блок finally: Программа завершила попытку ввода.");
            myScanner.close(); // Хорошая практика - закрывать сканнер в finally
        }
    }
}
