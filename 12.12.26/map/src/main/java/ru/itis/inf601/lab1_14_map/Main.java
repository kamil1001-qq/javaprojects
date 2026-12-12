package ru.itis.inf601.lab1_14_map;

public class Main {
    static void main(String[] args) {
        IMap map = new MapImpl();
        map.put(1, "1");
        map.put(3, "1");
        map.put(2, "1");
        map.put(1, "12");
        map.put(7, "1");

        try {
            // map.remove(4);
            System.out.println(map.get(5));
        } catch (EmptyMapException | KeyNotFoundException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(map);

        System.out.println("Ключи:");
        for (int i: map.keys()) {
            System.out.print(i + " ");
        }

        System.out.println("\nЗначения:");
        for (String i: map.values()) {
            System.out.print(i + " ");
        }
    }
}
