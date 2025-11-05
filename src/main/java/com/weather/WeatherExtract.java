package com.weather;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;

public class WeatherExtract {
    public static WeatherData parseWeather(String json) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode rootNode = objectMapper.readTree(json);

        // Ensure API response is valid
        if (!rootNode.has("current_condition") || rootNode.get("current_condition").isEmpty()) {
            System.out.println("Invalid city. No weather data found.");
            return null; // Invalid response
        }

        JsonNode currentCondition = rootNode.get("current_condition").get(0);

        // Extract weather details
        WeatherData weatherData = new WeatherData(
                currentCondition.get("temp_C").asText(),
                currentCondition.get("humidity").asText(),
                currentCondition.get("windspeedKmph").asText(),
                currentCondition.get("uvIndex").asText(),
                currentCondition.get("weatherDesc").get(0).get("value").asText()
        );

        // Display weather details
        System.out.println("\n Weather:");
        System.out.println(" Temperature: " + weatherData.getTemperature() + "°C");
        System.out.println(" Humidity: " + weatherData.getHumidity() + "%");
        System.out.println(" Wind Speed: " + weatherData.getWindSpeed() + " km/h");
        System.out.println(" UV Index: " + weatherData.getUvIndex());
        System.out.println(" Condition: " + weatherData.getWeatherDesc());

        return weatherData; // Return extracted data
    }
}