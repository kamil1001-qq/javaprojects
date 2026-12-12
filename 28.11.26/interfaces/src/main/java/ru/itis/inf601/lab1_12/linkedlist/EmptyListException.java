package ru.itis.inf601.lab1_12.linkedlist;

public class EmptyListException extends RuntimeException {
    public EmptyListException() {
        super();
    }

    public EmptyListException(String s) {
        super(s);
    }
}
