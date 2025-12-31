package com.example.locationapi.service;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.node.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GoogleMapsService {

    @Value("${google.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    
    public String findNearestPlace(double lat, double lng, String type) {

        String url = "https://maps.googleapis.com/maps/api/place/nearbysearch/json"
                + "?location=" + lat + "," + lng
                + "&radius=5000"
                + "&type=" + type
                + "&key=" + apiKey;

        String response = restTemplate.getForObject(url, String.class);

        try {
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response);
            ArrayNode results = (ArrayNode) root.get("results");

            ArrayNode limitedResults = mapper.createArrayNode();

            for (int i = 0; i < Math.min(10, results.size()); i++) {
                limitedResults.add(results.get(i));
            }

            ((ObjectNode) root).set("results", limitedResults);

            return mapper.writeValueAsString(root);

        } catch (Exception e) {
            return response;
        }
    }

    
    public String getDistanceAndTime(
            double userLat, double userLng,
            double placeLat, double placeLng
    ) {

        String url = "https://maps.googleapis.com/maps/api/distancematrix/json"
                + "?origins=" + userLat + "," + userLng
                + "&destinations=" + placeLat + "," + placeLng
                + "&key=" + apiKey;

        return restTemplate.getForObject(url, String.class);
    }
}