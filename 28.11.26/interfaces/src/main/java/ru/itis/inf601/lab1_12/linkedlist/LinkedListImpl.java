package ru.itis.inf601.lab1_12.linkedlist;

public class LinkedListImpl implements ILinkedList {
    private Node first;
    private Node last;

    @Override
    public int size() {// вернуть размер
        int s = 0;
        Node current = first;
        while (current != null) {
            s ++;
            current = current.getNext();
        }

        return s;
    }

    @Override
    public int get(int position) { // получить по индексу
        if (position >= 0 && size() >= position + 1) {
            Node current = first;
            for (int i = 0; i < position; i++) {
                current = current.getNext();
            }
            return current.getValue();
        }

        else {
            throw new IllegalPositionException("Illegal position");
        }
    }

    @Override
    public void add(int value, int position) { // добавляем на индекс position, остальные двигаем

        if (position < 0 || position > size()) {
            throw new IllegalPositionException("Illegal position");
        }

        Node newNode = new Node(value);

        if (position == 0) { // в начало
            newNode.setNext(first);
            first = newNode;

            if (last == null) {
                last = newNode;
            }

            return;
        }

        Node current = first;
        for (int currentIndex = 0; currentIndex < position - 1; currentIndex++) {
            current = current.getNext();
        }

        newNode.setNext(current.getNext());
        current.setNext(newNode);

        // если вставили в конец то это теперь last
        if (newNode.getNext() == null) {
            last = newNode;
        }
    }

    @Override
    public void delete(int position) {
        if (position < 0 || position >= size()) {
            throw new IllegalPositionException("Illegal position");
        }

        if (size() == 1) {
            first = null;
            last = null;
            return;
        }

        if (position == 0) {
            first = first.getNext();
            return;
        }

        Node current = first;
        for (int i = 0; i < position - 1; i++) {
            current = current.getNext();
        }
        Node nodeToRemove = current.getNext();

        if (nodeToRemove == last) {
            current.setNext(null);
            last = current;
            return;
        }

        current.setNext(nodeToRemove.getNext());
    }

    @Override
    public int pop() { // вернуть последний элемент и удалить его из списка
        if (size() == 0) throw new EmptyListException("Linked list is empty");
        else if (size() == 1) {
            int lastValue = last.getValue();
            last = null;
            first = null;
            return lastValue;
        } else if (size() == 2) {
            int lastValue = last.getValue();
            last = first;
            first.setNext(null);
            return lastValue;
        }
        Node current = first;
        for (int i = 0; i <= size() - 3; i++) {
            current = current.getNext();
        }
        int lastValue = last.getValue();
        current.setNext(null);
        last = current;
        return lastValue;
    }

    @Override
    public void add(int value) { // добавить в конец
        if (size() == 0) {
            first = new Node(value);
            last = first;
            return;
        }
        Node valueNode = new Node(value);
        last.setNext(valueNode);
        last = valueNode;
    }

    public Node getFirst() {
        if (first == null) throw new EmptyListException("Linked list is empty");
        return first;
    }

    public void setFirst(Node first) {
        this.first = first;
    }

    public Node getLast() {
        if (first == null) throw new EmptyListException("Linked list is empty");
        return last;
    }

    public void setLast(Node last) { this.last = last;
    }
}
