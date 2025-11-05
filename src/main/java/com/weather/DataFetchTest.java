package com.weather;

import java.io.IOException;

public class DataFetchTest {
    public static void main(String[] args) {
        try {
            String jsonResponse = DataFetch.getWeather("Athens");
            System.out.println(jsonResponse); // Print the raw JSON response
        } catch (IOException | InterruptedException e) {
            System.err.println("Error fetching weather data: " + e.getMessage());
        }
    }
}
