package com.example.RecyclingApp.controller;

import com.example.RecyclingApp.dto.PlaceDTO;
import com.example.RecyclingApp.dto.PlaceSearchResponse;
import com.example.RecyclingApp.service.GoogleMapsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/recycling")

public class GoogleMapsController {
    private final GoogleMapsService googleMapsService;

    @GetMapping("/api/batteries")
    @ResponseBody
    public List<PlaceDTO> getBatteries(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "1000") double radius
    ) {
        List<PlaceDTO> results = new ArrayList<>();
        for (String query : List.of("Tesco", "Aldi")) {
            PlaceSearchResponse response = googleMapsService.searchPlaces(query, lat, lng, radius);

            if (response != null && response.getPlaces() != null) {
                results.addAll(response.getPlaces());
            }
        }

        return results;
    }

    @GetMapping("/api/drink-cans")
    @ResponseBody
    public List<PlaceDTO> getDrinkCans(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "1000") double radius
    ) {
        List<PlaceDTO> results = new ArrayList<>();
        for (String query : List.of("Tesco", "Aldi", "SuperValu", "Dunnes Stores", "Marks & Spencer", "Polonez")) {
            PlaceSearchResponse response = googleMapsService.searchPlaces(query, lat, lng, radius);

            if (response != null && response.getPlaces() != null) {
                results.addAll(response.getPlaces());
            }
        }

        return results;
    }

    @GetMapping("/api/plastic-bottles")
    @ResponseBody
    public List<PlaceDTO> getPlasticBottles(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "1000") double radius
    ) {
        List<PlaceDTO> results = new ArrayList<>();
        for (String query : List.of("Tesco", "Aldi", "SuperValu", "Dunnes Stores", "Marks & Spencer", "Polonez")) {
            PlaceSearchResponse response = googleMapsService.searchPlaces(query, lat, lng, radius);

            if (response != null && response.getPlaces() != null) {
                results.addAll(response.getPlaces());
            }
        }

        return results;
    }

    @GetMapping("/api/glass-banks")
    @ResponseBody
    public List<PlaceDTO> getGlassBanks(
            @RequestParam double lat,
            @RequestParam double lng,
            @RequestParam(defaultValue = "1000") double radius
    ) {
        List<PlaceDTO> results = new ArrayList<>();
        for (String query : List.of("Glass bank", "Bottle bank", "Recylcing Point(Glass)", "Glass Recycling Point",
                "Glass Recycling Centre")) {
            PlaceSearchResponse response = googleMapsService.searchPlaces(query, lat, lng, radius);

            if (response != null && response.getPlaces() != null) {
                results.addAll(response.getPlaces());
            }
        }

        return results;
    }

    @GetMapping("/api/photo")
    @ResponseBody
    public PlaceDTO.PhotoMediaDTO getPhoto(
            @RequestParam String name
    ) {
        return googleMapsService.getPhotoUri(name);
    }
}



