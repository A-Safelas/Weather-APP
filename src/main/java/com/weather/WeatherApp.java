package com.weather;

import java.io.IOException;
import java.util.Scanner;

public class WeatherApp {
    public static void main(String[] args) {
        //Create DB
        DB.createDatabase();

        // For User input
        Scanner scanner = new Scanner(System.in);

        while (true) {
            //Menu
            System.out.println("\nMenu:");
            System.out.println("1. Search for weather");
            System.out.println("2. View most searched city");
            System.out.println("3. View average temperature");
            System.out.println("4. Clear Database");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");

            //Input valdation check
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a number between 1 and 5");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            //Make sure choice is between 1 and 5
            if (choice < 1 || choice > 5) {
                System.out.println("Please enter a number between 1 and 5.");
                continue;
            }

            // User choice handling
            switch (choice) {
                //User picks to search for weather
                case 1:
                    System.out.print("Enter a city name: ");
                    String city = scanner.nextLine().trim();

                    //Makes sure city is valid
                    if (!city.matches("^[a-zA-Z\\s'-]+$")) {
                        System.out.println("Invalid city name. Please use only letters, spaces, dashes, or apostrophes.");
                        continue;
                    }

                    //Weather Data fetch
                    try {
                        String jsonResponse = DataFetch.getWeather(city);
                        if (jsonResponse == null || jsonResponse.isEmpty()) {
                            System.out.println("No data found. Check city name and try again.");
                            continue;
                        }
                        // Weather data parse
                        WeatherData weatherData = WeatherExtract.parseWeather(jsonResponse);
                        if (weatherData == null) {
                            continue; // Don't store invalid results
                        }

                        //Stores data in  DB
                        DB.insertWeatherData(
                                city,
                                weatherData.getTemperature(),
                                weatherData.getHumidity(),
                                weatherData.getWindSpeed(),
                                weatherData.getUvIndex(),
                                weatherData.getWeatherDesc()
                        );

                    } catch (IOException | InterruptedException e) {
                        System.err.println("Error: " + e.getMessage());
                    }
                    break;

                //User picks to search for most searched city
                case 2:
                    System.out.println(DB.getMostSearchedCity());
                    break;

                //User picks to search for avgTemp
                case 3:
                    System.out.println(DB.getAverageTemperature());
                    break;

                //User picks to clear the DB
                case 4:
                    DB.clearDatabase();
                    break;

                //User picks to exit the app
                case 5:
                    System.out.println("Thank you for trying out WeatherApp");
                    scanner.close();
                    return;
            }
        }
    }
}
