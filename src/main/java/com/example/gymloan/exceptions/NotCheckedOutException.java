package com.example.gymloan.exceptions;

public class NotCheckedOutException extends Exception {
    public NotCheckedOutException(String id) {
        super("Equipment is not currently checked out: " + id);
    }
}