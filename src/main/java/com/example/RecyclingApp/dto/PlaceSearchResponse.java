package com.example.RecyclingApp.dto;

import lombok.Data;

import java.util.List;

@Data
public class PlaceSearchResponse {
    private List<PlaceDTO> places;
}
