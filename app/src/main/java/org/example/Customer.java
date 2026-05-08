package org.example;

public class Customer {
    private String name;
    private boolean isMember;
    private boolean isPremium;

    public Customer(String name, boolean isMember, boolean isPremium) {
        this.name = name;
        this.isMember = isMember;
        this.isPremium = isPremium;
    }

    public String getName() { return name; }
    public boolean isMember() { return isMember; }
    public boolean isPremium() { return isPremium; }
}