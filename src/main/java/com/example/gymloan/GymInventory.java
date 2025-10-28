package com.example.gymloan;

import com.example.gymloan.exceptions.*;
import java.util.*;

public class GymInventory {
    private final Map<String, Equipment> equipmentMap = new HashMap<>();
    private final Map<String, Member> memberMap = new HashMap<>();
    private final List<LoanRecord> loanHistory = new ArrayList<>();

    public void addEquipment(Equipment equipment) { equipmentMap.put(equipment.getId(), equipment); }
    public void addMember(Member member) { memberMap.put(member.getId(), member); }

    public void checkoutEquipment(String memberId, String equipmentId)
            throws EquipmentNotFoundException, AlreadyCheckedOutException {
        Equipment equipment = equipmentMap.get(equipmentId);
        Member member = memberMap.get(memberId);

        if (equipment == null) throw new EquipmentNotFoundException(equipmentId);
        if (equipment.isCheckedOut()) throw new AlreadyCheckedOutException(equipmentId);
        if (member == null) throw new IllegalArgumentException("Member not found: " + memberId);

        equipment.setCheckedOut(true);
        loanHistory.add(new LoanRecord(member, equipment));
    }

    public void returnEquipment(String equipmentId)
            throws EquipmentNotFoundException, NotCheckedOutException {
        Equipment equipment = equipmentMap.get(equipmentId);
        if (equipment == null) throw new EquipmentNotFoundException(equipmentId);
        if (!equipment.isCheckedOut()) throw new NotCheckedOutException(equipmentId);

        equipment.setCheckedOut(false);
        loanHistory.stream()
                .filter(l -> l.getEquipment().equals(equipment) && l.getReturnTime() == null)
                .findFirst()
                .ifPresent(LoanRecord::markReturned);
    }

    public List<LoanRecord> getLoanHistory() { return Collections.unmodifiableList(loanHistory); }
    public List<Equipment> getAvailableEquipment() {
        return equipmentMap.values().stream().filter(e -> !e.isCheckedOut()).toList();
    }
    public List<Equipment> getCheckedOutEquipment() {
        return equipmentMap.values().stream().filter(Equipment::isCheckedOut).toList();
    }
}