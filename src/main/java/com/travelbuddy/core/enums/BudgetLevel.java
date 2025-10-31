package com.travelbuddy.core.enums;

public enum BudgetLevel {
    ECONOMY("Hostels, shared rides, street food"),
    COMFORT("Mid-tier hotels, reliable transit, curated outings"),
    LUXURY("Premium stays, private cars, fine dining");

    private final String details;
    BudgetLevel(String details) { this.details = details; }
    @Override public String toString() { return name().substring(0,1).toUpperCase() + name().substring(1).toLowerCase() + " – " + details; }
}
