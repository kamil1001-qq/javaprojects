package ru.itis.inf601.lab1_14_map;

public class MapImpl implements IMap {
    private Node first;
    private int size;

    @Override
    public void put(int key, String value) {
        if (first == null) {
            first = new Node(new EntryImpl(key, value));
            size++;
            return;
        }

        Node current = first;
        Node last = null;
        while (current != null) {
            last = current;
            if (current.getPair().getKey() == key) {
                current.setPair(new EntryImpl(key, value));
                return;
            }
            current = current.getNext();
        }
        last.setNext(new Node(new EntryImpl(key, value)));
        size++;
    }

    @Override
    public String get(int key) throws EmptyMapException, KeyNotFoundException {
        if (size == 0) {
            throw new EmptyMapException("Операция невозможна, список пуст.");
        }
        Node current = first;
        while (current != null) {
            if (current.getPair().getKey() == key) {
                return current.getPair().getValue();
            }
            current = current.getNext();
        }
        throw new KeyNotFoundException("Элемент с таким ключом не найден.");
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public String remove(int key) throws EmptyMapException{
        if (size == 0) {
            throw new EmptyMapException("Операция невозможна, список пуст.");
        }

        if (first.getPair().getKey() == key) {
            first = first.getNext();
            size--;
            return first.getPair().getValue();
        }

        Node current = first.getNext();
        Node prev = first;

        while (current != null) {
            if(current.getPair().getKey() == key) {
                String removed = current.getPair().getValue();
                prev.setNext(current.getNext());
                size--;
                return removed;
            }
            prev = current;
            current = current.getNext();
        }
        throw new KeyNotFoundException("Элемент с таким ключом не найден.");
    }

    @Override
    public int[] keys() {
        int[] keys = new int[size];
        Node current = first;
        int index = 0;
        while(current != null) {
            keys[index++] = current.getPair().getKey();
            current = current.getNext();
        }
        return keys;
    }

    @Override
    public String[] values() {
        String[] values = new String[size];
        Node current = first;
        int index = 0;
        while(current != null) {
            values[index++] = current.getPair().getValue();
            current = current.getNext();
        }
        return values;
    }
    @Override
    public String toString() {
        String s = "";
        Node current = first;

        while(current != null) {
            s += current.getPair();
            if (current.getNext() != null) s += ", ";
            current = current.getNext();
        }

        return s;
    }
}
