# Indian Cities Trip Planner

A simple itinerary website for planning trips to the top 8 Indian cities. Users can select a city, browse destination spots, and calculate their total trip budget.

## Features

- **City Selection**: Choose from 8 top Indian cities (Mumbai, Delhi, Bangalore, Kolkata, Chennai, Hyderabad, Jaipur, Agra)
- **Destination Spots**: Browse and select popular destinations for each city
- **Budget Calculator**: Calculate total trip budget including:
  - Entry fees for selected destinations
  - Accommodation costs
  - Food expenses
  - Transportation costs

## Technology Stack

- **Frontend**: HTML, CSS, JavaScript
- **Backend**: Java (using Java's built-in HttpServer)
- **Build Tool**: Maven
- **JSON Processing**: Gson

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

## Setup and Running

### 1. Compile the project

```bash
mvn clean compile
```

### 2. Run the server

```bash
mvn exec:java -Dexec.mainClass="com.itinerary.server.ItineraryServer"
```

Or compile and run manually:

```bash
# Compile
mvn clean package

# Run
java -cp target/trip-planner-1.0-SNAPSHOT.jar:target/dependency/* com.itinerary.server.ItineraryServer
```

### 3. Access the application

Open your web browser and navigate to:
```
http://localhost:8080
```

## Project Structure

```
.
├── pom.xml                          # Maven configuration
├── README.md                        # This file
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── itinerary/
        │           ├── model/
        │           │   ├── City.java
        │           │   └── Destination.java
        │           ├── service/
        │           │   └── CityService.java
        │           └── server/
        │               └── ItineraryServer.java
        └── webapp/
            ├── index.html
            ├── style.css
            └── script.js
```

## Usage

1. **Select a City**: Choose one of the 8 Indian cities from the dropdown
2. **Browse Destinations**: View available destination spots for the selected city
3. **Select Destinations**: Click on destination cards to select/deselect them
4. **Set Trip Details**: Enter the number of days and daily food expense
5. **Calculate Budget**: Click "Calculate Total Budget" to see the estimated cost breakdown

## API Endpoints

- `GET /api/cities` - Get list of all available cities
- `GET /api/city?name={cityName}` - Get destinations for a specific city
- `POST /api/budget` - Calculate total budget
  ```json
  {
    "cityName": "Mumbai",
    "destinations": ["Gateway of India", "Marine Drive"],
    "days": 3,
    "dailyExpense": 1000
  }
  ```

## Notes

- The server runs on port 8080 by default
- Accommodation cost is fixed at ₹2,000 per day
- Local transportation cost is fixed at ₹500 per day
- Entry fees vary by destination (some are free)

## Future Enhancements

- Add more cities
- Include hotel booking integration
- Add weather information
- Include travel time estimates
- Save and load trip plans

