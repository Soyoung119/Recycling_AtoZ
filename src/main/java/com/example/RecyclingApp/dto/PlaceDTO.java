package com.example.RecyclingApp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PlaceDTO {
    private String id;
    private String formattedAddress;
    private LocationDTO location;
    private DisplayNameDTO displayName;
    private List<PhotoDTO> photos;

    @Data
    public static class LocationDTO{
        private double latitude;
        private double longitude;
    }

    @Data
    public static class DisplayNameDTO{
        private String text;
    }

    @Data
    public static class PhotoDTO {
        private String name;
        private int widthPx;
        private int heightPx;
    }

    @Data
    public static class PhotoMediaDTO {
        private String name;
        private String photoUri;
    }
}
