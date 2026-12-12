package ru.itis.inf601.lab1_12.linkedlist;


public class Main {
    static void main(String[] args) {
//        Node node1 = new Node(1);
//        Node node2 = new Node(2);
//
//        // связываем 1 и 2
//        node1.setNext(node2);
//
//        Node node3 = new Node(3);
//        node2.setNext(node3);
//
//        Node node4 = new Node(4);
//        node3.setNext(node4);
//
//        System.out.println(node1);
//        System.out.println(node1.getNext());
//        System.out.println(node1.getNext().getNext());
//        System.out.println(node1.getNext().getNext().getNext());
//
//        Node current = node1;
//        for (int i = 0; i < 4; i++) {
//            System.out.println(current);
//            current = current.getNext();
//        }
//        System.out.println("current: " + current);
//
//        /* добавление в конец
//        1. От первого элемента переходим последовательно к последнему
//        2. Создаём новый узел
//        3. Проставляем ссылку next в последнем элементе на вновь созданный */
//
//        current = node1;
//        while(current.getNext() != null) {
//            current = current.getNext();
//            System.out.println(current.getNext());
//        }
//        Node newNode = new Node(5);
//        current.setNext(newNode);

        // примеры
        LinkedListImpl list = new LinkedListImpl();

        System.out.println("Начальный размер: " + list.size());
        System.out.println("Хотим вызвать pop у пустого списка: ");
        try {
            int removedNodeValue = list.pop();
            System.out.println("Удалили: " + removedNodeValue);
        } catch (EmptyListException e) {
            System.out.println(e.getMessage());
        }

        list.add(4);
        list.add(8);
        list.push(3);
        try {
            list.add(15, 1);
        }
        catch (IllegalPositionException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Размер списка после добавления: " + list.size());

        System.out.println("Добавляем элемент на несуществующую позицию:");
        try {
            list.add(12, -1);
        }
        catch (IllegalPositionException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Весь список:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        list.delete(2);
        System.out.println("Весь список после удаления 3го элемента:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        try {
            System.out.println("Элемент с индексом 1: " + list.get(1));
        }
        catch (IllegalPositionException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Хотим получить элемент с несуществующей позиции:");
        try {
            list.get(108);
        }
        catch (IllegalPositionException e) {
            System.out.println(e.getMessage());
        }

        try {
            list.delete(1);
            System.out.println("Удалили элемент с индексом 1");
        }
        catch (IllegalPositionException e) {
            System.out.println(e.getMessage());
        }

        try {
            int removedNodeValue = list.pop();
            System.out.println("Удалили через pop():" + removedNodeValue);
        } catch (EmptyListException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Весь список: ");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println("Хотим удалить элемент с несуществующей позиции:");

        try {
            list.delete(47);
        }
        catch (IllegalPositionException e) {
            System.out.println(e.getMessage());
        }

        try {
            int removedNodeValue = list.pop();
            System.out.println("Удалили через pop():" + removedNodeValue);
        } catch (EmptyListException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Размер списка: " + list.size());

        System.out.println("Хотим получить первый элемент у пустого списка: ");
        try {
            System.out.println("Первый элемент: " + list.getFirst());
        } catch (EmptyListException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("Хотим получить последний элемент у пустого списка: ");
        try {
            System.out.println("Последний элемент: " + list.getLast());
        } catch (EmptyListException e) {
            System.out.println(e.getMessage());
        }
    }
}
