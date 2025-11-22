package com.itinerary.model;

import java.util.List;

public class City {
    private String name;
    private List<Destination> destinations;
    
    public City() {}
    
    public City(String name, List<Destination> destinations) {
        this.name = name;
        this.destinations = destinations;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public List<Destination> getDestinations() {
        return destinations;
    }
    
    public void setDestinations(List<Destination> destinations) {
        this.destinations = destinations;
    }
}

