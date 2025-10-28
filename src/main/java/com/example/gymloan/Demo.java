package com.example.gymloan;

public class Demo {
    public static void main(String[] args) throws Exception {
        GymInventory inventory = new GymInventory();

        inventory.addEquipment(new Equipment("E1", "Canoe"));
        inventory.addEquipment(new Equipment("E2", "Basketball"));
        inventory.addMember(new Member("M1", "Alice"));

        inventory.checkoutEquipment("M1", "E1");
        System.out.println("Checked out items: " + inventory.getCheckedOutEquipment());

        inventory.returnEquipment("E1");
        System.out.println("Available items: " + inventory.getAvailableEquipment());
    }
}