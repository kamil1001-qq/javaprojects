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

        list.add(4);
        list.add(8);
        list.push(3);
        list.add(15, 1);

        System.out.println("Размер списка после добавления: " + list.size());

        System.out.println("Весь список:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        list.delete(2);
        System.out.println("Весь список после удаления 3го элемента:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        int removedNodeValue = list.pop();
        System.out.println("Удалили: " + removedNodeValue);

        list.delete(1);
        System.out.println("Весь список после удаления " + removedNodeValue + " и элемента с индексом 1:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}
