package com.example.gymloan.exceptions;

public class EquipmentNotFoundException extends Exception {
    public EquipmentNotFoundException(String id) {
        super("Equipment not found: " + id);
    }
}