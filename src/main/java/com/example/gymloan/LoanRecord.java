package com.example.gymloan;

import java.time.LocalDateTime;

public class LoanRecord {
    private final Member member;
    private final Equipment equipment;
    private final LocalDateTime checkoutTime;
    private LocalDateTime returnTime;

    public LoanRecord(Member member, Equipment equipment) {
        this.member = member;
        this.equipment = equipment;
        this.checkoutTime = LocalDateTime.now();
    }

    public Member getMember() { return member; }
    public Equipment getEquipment() { return equipment; }
    public LocalDateTime getCheckoutTime() { return checkoutTime; }
    public LocalDateTime getReturnTime() { return returnTime; }
    public void markReturned() { this.returnTime = LocalDateTime.now(); }

    @Override
    public String toString() {
        return member + " checked out " + equipment + " at " + checkoutTime +
               (returnTime != null ? ", returned at " + returnTime : "");
    }
}