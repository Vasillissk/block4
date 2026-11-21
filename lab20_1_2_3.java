package block4;

import java.io.Serializable;

class Animal implements Serializable {
    String name = "Животное";
}

class ThreeParams<T extends Comparable<T>, V extends Animal & Serializable, K> {
    private T t;
    private V v;
    private K k;

    public ThreeParams(T t, V v, K k) {
        this.t = t;
        this.v = v;
        this.k = k;
    }

    public T getT() {
        return t;
    }
    public V getV() {
        return v;
    }
    public K getK() {
        return k;
    }

    public void printClassNames() {
        System.out.println("Класс T: " + t.getClass().getName());
        System.out.println("Класс V: " + v.getClass().getName());
        System.out.println("Класс K: " + k.getClass().getName());
    }
}

// Тестер для Заданий 1-3
public class lab20_1_2_3 {
    public static void main(String[] args) {
        ThreeParams<Integer, Animal, String> obj = new ThreeParams<>(10, new Animal(), "Привет");
        obj.printClassNames();
    }
}
