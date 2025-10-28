package com.example.gymloan.exceptions;

public class AlreadyCheckedOutException extends Exception {
    public AlreadyCheckedOutException(String id) {
        super("Equipment is already checked out: " + id);
    }
}