package com.example.locationapi.Controller;

import com.example.locationapi.service.GoogleMapsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/location")
public class LocationController {

    @Autowired
    private GoogleMapsService mapsService;

    
    @GetMapping("/hello")
    public ResponseEntity<String> hello() {
        return ResponseEntity.ok("Backend is working!");
    }

  
    @GetMapping("/nearest")
    public ResponseEntity<String> nearestPlaces(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam String type
    ) {
        String response = mapsService.findNearestPlace(lat, lng, type);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/distance-one")
    public ResponseEntity<String> distanceOne(
            @RequestParam double userLat,
            @RequestParam double userLng,
            @RequestParam double placeLat,
            @RequestParam double placeLng
    ) {
        String response = mapsService.getDistanceAndTime(
                userLat, userLng, placeLat, placeLng
        );
        return ResponseEntity.ok(response);
    }
}