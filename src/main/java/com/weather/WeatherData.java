package com.weather;

public class WeatherData {
    private final String temperature;
    private final String humidity;
    private final String windSpeed;
    private final String uvIndex;
    private final String weatherDesc;

    public WeatherData(String temperature, String humidity, String windSpeed, String uvIndex, String weatherDesc) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.uvIndex = uvIndex;
        this.weatherDesc = weatherDesc;
    }

    public String getTemperature() { return temperature; }
    public String getHumidity() { return humidity; }
    public String getWindSpeed() { return windSpeed; }
    public String getUvIndex() { return uvIndex; }
    public String getWeatherDesc() { return weatherDesc; }
}