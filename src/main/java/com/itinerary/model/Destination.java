package com.itinerary.model;

public class Destination {
    private String name;
    private String description;
    private double entryFee;
    private String category; // e.g., "Historical", "Religious", "Entertainment"
    
    public Destination() {}
    
    public Destination(String name, String description, double entryFee, String category) {
        this.name = name;
        this.description = description;
        this.entryFee = entryFee;
        this.category = category;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public double getEntryFee() {
        return entryFee;
    }
    
    public void setEntryFee(double entryFee) {
        this.entryFee = entryFee;
    }
    
    public String getCategory() {
        return category;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
}

