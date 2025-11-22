package com.itinerary.service;

import com.itinerary.model.City;
import com.itinerary.model.Destination;
import java.util.*;

public class CityService {
    private Map<String, City> cities;
    
    public CityService() {
        initializeCities();
    }
    
    private void initializeCities() {
        cities = new HashMap<>();
        
        // Mumbai
        List<Destination> mumbaiDestinations = Arrays.asList(
            new Destination("Gateway of India", "Historic arch monument", 0, "Historical"),
            new Destination("Marine Drive", "Scenic waterfront promenade", 0, "Scenic"),
            new Destination("Elephanta Caves", "Ancient rock-cut caves", 40, "Historical"),
            new Destination("Bandra-Worli Sea Link", "Modern engineering marvel", 0, "Modern"),
            new Destination("Siddhivinayak Temple", "Famous Hindu temple", 0, "Religious")
        );
        cities.put("Mumbai", new City("Mumbai", mumbaiDestinations));
        
        // Delhi
        List<Destination> delhiDestinations = Arrays.asList(
            new Destination("Red Fort", "Historic fort complex", 35, "Historical"),
            new Destination("India Gate", "War memorial arch", 0, "Historical"),
            new Destination("Qutub Minar", "Ancient minaret", 30, "Historical"),
            new Destination("Lotus Temple", "Bahá'í House of Worship", 0, "Religious"),
            new Destination("Akshardham Temple", "Hindu temple complex", 170, "Religious")
        );
        cities.put("Delhi", new City("Delhi", delhiDestinations));
        
        // Bangalore
        List<Destination> bangaloreDestinations = Arrays.asList(
            new Destination("Lalbagh Botanical Garden", "Botanical garden", 20, "Nature"),
            new Destination("Cubbon Park", "Public park", 0, "Nature"),
            new Destination("Bangalore Palace", "Royal palace", 230, "Historical"),
            new Destination("ISKCON Temple", "Hindu temple", 50, "Religious"),
            new Destination("Vidhana Soudha", "State legislature building", 0, "Modern")
        );
        cities.put("Bangalore", new City("Bangalore", bangaloreDestinations));
        
        // Kolkata
        List<Destination> kolkataDestinations = Arrays.asList(
            new Destination("Victoria Memorial", "Museum and memorial", 30, "Historical"),
            new Destination("Howrah Bridge", "Iconic cantilever bridge", 0, "Modern"),
            new Destination("Dakshineswar Kali Temple", "Hindu temple", 0, "Religious"),
            new Destination("Indian Museum", "Oldest museum in India", 50, "Historical"),
            new Destination("Park Street", "Famous street for food and shopping", 0, "Entertainment")
        );
        cities.put("Kolkata", new City("Kolkata", kolkataDestinations));
        
        // Chennai
        List<Destination> chennaiDestinations = Arrays.asList(
            new Destination("Marina Beach", "Longest urban beach", 0, "Scenic"),
            new Destination("Kapaleeshwarar Temple", "Ancient Hindu temple", 0, "Religious"),
            new Destination("Fort St. George", "Historic fort", 15, "Historical"),
            new Destination("Guindy National Park", "National park", 30, "Nature"),
            new Destination("Valluvar Kottam", "Memorial monument", 5, "Historical")
        );
        cities.put("Chennai", new City("Chennai", chennaiDestinations));
        
        // Hyderabad
        List<Destination> hyderabadDestinations = Arrays.asList(
            new Destination("Charminar", "Iconic monument", 5, "Historical"),
            new Destination("Golconda Fort", "Historic fort", 15, "Historical"),
            new Destination("Hussain Sagar Lake", "Artificial lake", 0, "Scenic"),
            new Destination("Ramoji Film City", "Film studio complex", 1150, "Entertainment"),
            new Destination("Salar Jung Museum", "Art museum", 20, "Historical")
        );
        cities.put("Hyderabad", new City("Hyderabad", hyderabadDestinations));
        
        // Jaipur
        List<Destination> jaipurDestinations = Arrays.asList(
            new Destination("Hawa Mahal", "Palace of Winds", 50, "Historical"),
            new Destination("Amber Fort", "Historic fort", 100, "Historical"),
            new Destination("City Palace", "Royal palace complex", 200, "Historical"),
            new Destination("Jantar Mantar", "Astronomical observatory", 50, "Historical"),
            new Destination("Nahargarh Fort", "Historic fort", 50, "Historical")
        );
        cities.put("Jaipur", new City("Jaipur", jaipurDestinations));
        
        // Agra
        List<Destination> agraDestinations = Arrays.asList(
            new Destination("Taj Mahal", "Iconic marble mausoleum", 50, "Historical"),
            new Destination("Agra Fort", "Historic fort", 35, "Historical"),
            new Destination("Fatehpur Sikri", "Historic city", 40, "Historical"),
            new Destination("Itmad-ud-Daulah", "Marble tomb", 20, "Historical"),
            new Destination("Mehtab Bagh", "Mughal garden", 15, "Scenic")
        );
        cities.put("Agra", new City("Agra", agraDestinations));
    }
    
    public List<String> getAllCityNames() {
        return new ArrayList<>(cities.keySet());
    }
    
    public City getCity(String cityName) {
        return cities.get(cityName);
    }
    
    public double calculateBudget(String cityName, List<String> selectedDestinations, int days, double dailyExpense) {
        City city = cities.get(cityName);
        if (city == null) {
            return 0;
        }
        
        double totalEntryFee = 0;
        for (String destName : selectedDestinations) {
            for (Destination dest : city.getDestinations()) {
                if (dest.getName().equals(destName)) {
                    totalEntryFee += dest.getEntryFee();
                    break;
                }
            }
        }
        
        double accommodation = days * 2000; // Average hotel cost per day
        double food = days * dailyExpense;
        double transportation = days * 500; // Local transportation
        
        return totalEntryFee + accommodation + food + transportation;
    }
}

