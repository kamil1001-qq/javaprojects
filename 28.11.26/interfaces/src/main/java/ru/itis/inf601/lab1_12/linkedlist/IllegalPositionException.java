package ru.itis.inf601.lab1_12.linkedlist;

public class IllegalPositionException extends IllegalArgumentException {
    public IllegalPositionException() {
        super();
    }

    public IllegalPositionException(String s) {
        super(s);
    }
}
