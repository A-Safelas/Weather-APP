package com.weather;

import java.sql.*;
public class DB {
    private static final String DB_URL = "jdbc:sqlite:weather.db";

    public static void createDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS weather_searches (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "city TEXT, " +
                    "temperature TEXT, " +
                    "humidity TEXT, " +
                    "wind_speed TEXT, " +
                    "uv_index TEXT, " +
                    "weather_desc TEXT, " +
                    "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP)";
            stmt.execute(sql);
            System.out.println("Database ready.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void insertWeatherData(String city, String temperature, String humidity, String windSpeed, String uvIndex, String weatherDesc) {
        String insertSQL = "INSERT INTO weather_searches (city, temperature, humidity, wind_speed, uv_index, weather_desc) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {

            pstmt.setString(1, city);
            pstmt.setString(2, temperature);
            pstmt.setString(3, humidity);
            pstmt.setString(4, windSpeed);
            pstmt.setString(5, uvIndex);
            pstmt.setString(6, weatherDesc);

            pstmt.executeUpdate();
            System.out.println("Weather data for " + city + " saved successfully!");

        } catch (SQLException e) {
            System.out.println("Database insert error: " + e.getMessage());
        }
    }

    public static String getMostSearchedCity() {
        String sql = "SELECT city, COUNT(city) AS search_count FROM weather_searches GROUP BY city ORDER BY search_count DESC LIMIT 1";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return "Most searched city: " + rs.getString("city") + " (" + rs.getInt("search_count") + " times)";
            } else {
                return "No searches recorded yet.";
            }

        } catch (SQLException e) {
            return "Error retrieving data: " + e.getMessage();
        }
    }

    public static String getAverageTemperature() {
        String sql = "SELECT AVG(CAST(temperature AS INTEGER)) AS avg_temp FROM weather_searches WHERE temperature IS NOT NULL AND temperature != ''";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                int avgTemp = rs.getInt("avg_temp");

                // Check if the result was null (meaning no data)
                if (rs.wasNull()) {
                    return "No temperature data recorded yet.";
                }

                return avgTemp + "°C"; // Return only temperature value
            }

            return "No temperature data recorded yet."; // No records found

        } catch (SQLException e) {
            return "Error retrieving data: " + e.getMessage();
        }
    }


    public static void clearDatabase() {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            stmt.execute("DELETE FROM weather_searches");
            System.out.println("Database cleared");

        } catch (SQLException e) {
            System.out.println("Error clearing database: " + e.getMessage());
        }
    }

}
