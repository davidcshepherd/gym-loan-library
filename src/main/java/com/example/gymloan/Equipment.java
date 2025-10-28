package com.example.gymloan;

import java.util.Objects;

public class Equipment {
    private final String id;
    private final String name;
    private boolean checkedOut;

    public Equipment(String id, String name) {
        this.id = id;
        this.name = name;
        this.checkedOut = false;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isCheckedOut() { return checkedOut; }
    public void setCheckedOut(boolean checkedOut) { this.checkedOut = checkedOut; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Equipment)) return false;
        Equipment that = (Equipment) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() { return name + " (ID: " + id + ")"; }
}