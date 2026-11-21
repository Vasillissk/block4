package block4;

public class lab21_2_3 {

    static class UniversalArray<T> {
        private T[] array;

        public UniversalArray(T[] array) {
            this.array = array;
        }

        public T getElement(int index) {
            if (index >= 0 && index < array.length) {
                return array[index];
            } else {
                throw new IndexOutOfBoundsException("Неверный индекс: " + index);
            }
        }
    }

    public static void main(String[] args) {
        String[] words = {"Яблоко", "Банан", "Апельсин"};
        UniversalArray<String> stringArr = new UniversalArray<>(words);
        System.out.println("Элемент [1]: " + stringArr.getElement(1)); // Банан

        Double[] doubles = {1.5, 2.7, 3.14};
        UniversalArray<Double> doubleArr = new UniversalArray<>(doubles);
        System.out.println("Элемент [2]: " + doubleArr.getElement(2)); // 3.14
    }
}
