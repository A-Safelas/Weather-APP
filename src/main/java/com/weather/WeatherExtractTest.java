package com.weather;

import java.io.IOException;

public class WeatherExtractTest {
    public static void main(String[] args) {
        String sampleJson = "{ \"current_condition\": [{ \"temp_C\": \"18\", \"humidity\": \"65\", \"windspeedKmph\": \"12\", \"uvIndex\": \"5\", \"weatherDesc\": [{ \"value\": \"Clear Sky\" }] }] }";
        try {
            WeatherExtract.parseWeather(sampleJson);
        } catch (IOException e) {
            System.err.println("Error parsing weather data: " + e.getMessage());
        }
    }
}
