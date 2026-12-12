package ru.itis.inf601.lab1_12.linkedlist;

public interface ILinkedList {
    int size(); // вернуть размер
    int get(int position); // получить по индексу
    void add(int value, int position); // добавляем на позицию position, остальные двигаем
    void delete(int position); // удалить
    int pop(); // вернуть последний элемент и удалить его из списка
    void add(int value); // добавить в конец


    default void push(int value) { // просто копия add, не трогаем
        add(value);
    }
}
