package com.itinerary.server;

import com.google.gson.Gson;
import com.itinerary.model.City;
import com.itinerary.service.CityService;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.*;
import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

public class ItineraryServer {
    private static final int PORT = 8080;
    private CityService cityService;
    private Gson gson;
    
    public ItineraryServer() {
        this.cityService = new CityService();
        this.gson = new Gson();
    }
    
    public void start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        
        // Serve static files (HTML, CSS, JS)
        server.createContext("/", new StaticFileHandler());
        
        // API endpoints
        server.createContext("/api/cities", new CitiesHandler());
        server.createContext("/api/city", new CityHandler());
        server.createContext("/api/budget", new BudgetHandler());
        
        server.setExecutor(null);
        server.start();
        System.out.println("Server started on http://localhost:" + PORT);
    }
    
    class StaticFileHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String path = exchange.getRequestURI().getPath();
            
            if (path.equals("/") || path.equals("/index.html")) {
                path = "/index.html";
            }
            
            String filePath = "src/main/webapp" + path;
            File file = new File(filePath);
            
            if (!file.exists() || file.isDirectory()) {
                sendResponse(exchange, 404, "text/plain", "File not found");
                return;
            }
            
            String contentType = getContentType(filePath);
            byte[] fileBytes = readFile(file);
            sendResponse(exchange, 200, contentType, fileBytes);
        }
        
        private String getContentType(String filePath) {
            if (filePath.endsWith(".html")) return "text/html";
            if (filePath.endsWith(".css")) return "text/css";
            if (filePath.endsWith(".js")) return "application/javascript";
            if (filePath.endsWith(".json")) return "application/json";
            return "text/plain";
        }
        
        private byte[] readFile(File file) throws IOException {
            FileInputStream fis = new FileInputStream(file);
            byte[] data = new byte[(int) file.length()];
            fis.read(data);
            fis.close();
            return data;
        }
    }
    
    class CitiesHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("GET".equals(exchange.getRequestMethod())) {
                List<String> cities = cityService.getAllCityNames();
                String response = gson.toJson(cities);
                sendResponse(exchange, 200, "application/json", response);
            } else {
                sendResponse(exchange, 405, "text/plain", "Method not allowed");
            }
        }
    }
    
    class CityHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("GET".equals(exchange.getRequestMethod())) {
                String query = exchange.getRequestURI().getQuery();
                String cityName = null;
                
                if (query != null) {
                    for (String param : query.split("&")) {
                        String[] pair = param.split("=");
                        if (pair.length == 2 && "name".equals(pair[0])) {
                            cityName = java.net.URLDecoder.decode(pair[1], StandardCharsets.UTF_8);
                            break;
                        }
                    }
                }
                
                if (cityName != null) {
                    City city = cityService.getCity(cityName);
                    if (city != null) {
                        String response = gson.toJson(city);
                        sendResponse(exchange, 200, "application/json", response);
                    } else {
                        sendResponse(exchange, 404, "application/json", "{\"error\":\"City not found\"}");
                    }
                } else {
                    sendResponse(exchange, 400, "application/json", "{\"error\":\"City name required\"}");
                }
            } else {
                sendResponse(exchange, 405, "text/plain", "Method not allowed");
            }
        }
    }
    
    class BudgetHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if ("POST".equals(exchange.getRequestMethod())) {
                String requestBody = getRequestBody(exchange);
                Map<String, Object> request = gson.fromJson(requestBody, Map.class);
                
                String cityName = (String) request.get("cityName");
                @SuppressWarnings("unchecked")
                List<String> destinations = (List<String>) request.get("destinations");
                int days = ((Double) request.get("days")).intValue();
                double dailyExpense = ((Double) request.get("dailyExpense"));
                
                double budget = cityService.calculateBudget(cityName, destinations, days, dailyExpense);
                
                Map<String, Object> response = new HashMap<>();
                response.put("budget", budget);
                response.put("currency", "INR");
                
                String jsonResponse = gson.toJson(response);
                sendResponse(exchange, 200, "application/json", jsonResponse);
            } else {
                sendResponse(exchange, 405, "text/plain", "Method not allowed");
            }
        }
        
        private String getRequestBody(HttpExchange exchange) throws IOException {
            InputStream is = exchange.getRequestBody();
            BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            return sb.toString();
        }
    }
    
    private void sendResponse(HttpExchange exchange, int statusCode, String contentType, String response) throws IOException {
        sendResponse(exchange, statusCode, contentType, response.getBytes(StandardCharsets.UTF_8));
    }
    
    private void sendResponse(HttpExchange exchange, int statusCode, String contentType, byte[] response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.getResponseHeaders().set("Access-Control-Allow-Origin", "*");
        exchange.sendResponseHeaders(statusCode, response.length);
        OutputStream os = exchange.getResponseBody();
        os.write(response);
        os.close();
    }
    
    public static void main(String[] args) {
        try {
            ItineraryServer server = new ItineraryServer();
            server.start();
        } catch (IOException e) {
            System.err.println("Error starting server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

