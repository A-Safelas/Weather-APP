package com.weather;

import java.net.http.*;
import java.net.URI;
import java.io.IOException;

public class DataFetch {
    public static String getWeather(String city) throws IOException, InterruptedException {
        String url = "https://wttr.in/" + city + "?format=j1";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }

}

