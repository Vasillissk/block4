package block4;

class MinMax<T extends Comparable<T>> {
    private T[] array;

    public MinMax(T[] array) {
        this.array = array;
    }

    public T getMin() {
        T min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(min) < 0) 
                min = array[i];
        }
        return min;
    }

    public T getMax() {
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) 
                max = array[i];
        }
        return max;
    }
}

class Calculator {
    public static <T extends Number> double sum(T a, T b) {
        return a.doubleValue() + b.doubleValue();
    }
    public static <T extends Number> double multiply(T a, T b) {
        return a.doubleValue() * b.doubleValue();
    }
    public static <T extends Number> double divide(T a, T b) {
        return a.doubleValue() / b.doubleValue();
    }
    public static <T extends Number> double subtraction(T a, T b) {
        return a.doubleValue() - b.doubleValue();
    }
}

public class lab20_4 {
    public static void main(String[] args) {
        Integer[] intArr = {5, 2, 9, 1, 7};
        MinMax<Integer> mm = new MinMax<>(intArr);
        System.out.println("Min: " + mm.getMin() + ", Max: " + mm.getMax());

        System.out.println("Сумма: " + Calculator.sum(5, 2.5));
        System.out.println("Умножение: " + Calculator.multiply(3.0, 4));
    }
}
