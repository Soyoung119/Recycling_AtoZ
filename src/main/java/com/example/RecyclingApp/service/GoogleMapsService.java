package com.example.RecyclingApp.service;


import com.example.RecyclingApp.dto.PlaceDTO;
import com.example.RecyclingApp.dto.PlaceSearchResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;


@Service
public class GoogleMapsService {

    @Value("${google.maps.api-key}")
    private String apiKey;

    private final RestClient restClient = RestClient.create();

    public PlaceSearchResponse searchPlaces(
            String query,
            double latitude,
            double longitude,
            double radius
    ){
        return restClient.post()
                .uri("https://places.googleapis.com/v1/places:searchText")
                .contentType(MediaType.APPLICATION_JSON)
                .header("X-Goog-Api-Key",apiKey)
                .header("X-Goog-FieldMask",
                        "places.id,places.displayName,places.formattedAddress,places.location,places.googleMapsUri,places.photos")
                .body(Map.of(
                        "textQuery", query,
                        "locationBias", Map.of(
                                "circle", Map.of(
                                        "center", Map.of(
                                                "latitude", latitude,
                                                "longitude", longitude
                                        ),
                                        "radius", radius
                                )
                        )
                ))
                .retrieve()
                .body(PlaceSearchResponse.class);
    }

    public PlaceDTO.PhotoMediaDTO getPhotoUri(String photoName) {

        return restClient.get()
                .uri("https://places.googleapis.com/v1/" + photoName + "/media?maxWidthPx=600&skipHttpRedirect=true")
                .header("X-Goog-Api-Key", apiKey)
                .retrieve()
                .body(PlaceDTO.PhotoMediaDTO.class);
    }
}
