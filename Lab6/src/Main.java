import java.util.*;

/**
 * Виконавчий клас для демонстрації роботи FlowerSet.
 */
public class Main {
    public static void main(String[] args) {
        Flower rose = new Flower("Троянда", 15.0);
        Flower tulip = new Flower("Тюльпан", 10.0);
        Flower lily = new Flower("Лілія", 12.0);

        FlowerSet flowerSet = new FlowerSet();

        System.out.println("\nДодавання квітів");
        flowerSet.add(rose);
        flowerSet.add(tulip);
        flowerSet.add(lily);
        flowerSet.add(rose); // дубль не додасться
        printSet(flowerSet);

        System.out.println("\nПеревірка contains()");
        System.out.println("Чи є троянда? " + flowerSet.contains(rose));
        System.out.println("Чи є орхідея? " + flowerSet.contains(new Flower("Орхідея", 13.0)));

        System.out.println("\nВидалення квітки (видаляємо тюльпан)");
        flowerSet.remove(tulip);
        printSet(flowerSet);

        System.out.println("\nІнформаційні методи");
        System.out.println("Розмір множини:" + flowerSet.size());
        System.out.println("Порожня множина?" + flowerSet.isEmpty());

        System.out.println("\nДодавання колекції квітів");
        List<Flower> moreFlowers = Arrays.asList(
                new Flower("Орхідея", 30.0),
                new Flower("Гортензія", 20.0)
        );
        flowerSet.addAll(moreFlowers);
        printSet(flowerSet);

        System.out.println("\nЗалишаємо тільки троянду та лілію");
        List<Flower> keep = Arrays.asList(rose, lily);
        flowerSet.retainAll(keep);
        printSet(flowerSet);

        System.out.println("\nДемонстрація toArray()");
        Object[] arr = flowerSet.toArray();
        for (Object o : arr) {
            System.out.println(o);
        }
        System.out.println("Тип: " + arr.getClass().getSimpleName()); // Object[]

        System.out.println("\nДемонстрація toArray(T[] a)");
        Flower[] flowerArr = flowerSet.toArray(new Flower[0]);
        for (Flower f : flowerArr) {
            System.out.println(f);
        }
        System.out.println("Тип: " + flowerArr.getClass().getSimpleName()); // Flower[]

        System.out.println("\nОчищення множини");
        flowerSet.clear();
        System.out.println("Порожня множина?" + flowerSet.isEmpty());

        System.out.println("\nДемонстрація containsAll()");
        flowerSet.add(rose);
        flowerSet.add(lily);
        flowerSet.add(new Flower("Орхідея", 30.0));
        List<Flower> checkList = Arrays.asList(rose, lily);
        System.out.println("Містить троянду та лілію? " + flowerSet.containsAll(checkList));

        System.out.println("\nДемонстрація removeAll() (видаляємо троянду та лілію)");
        List<Flower> toRemove = Arrays.asList(rose, lily);
        flowerSet.removeAll(toRemove);
        System.out.println("Після removeAll():");
        for (Flower f : flowerSet) {
            System.out.println(f);
        }
}

        private static void printSet(FlowerSet set) {
        System.out.println("Вміст множини:");
        for (Flower f : set) {
            System.out.println(" - " + f);
        }
    }
}