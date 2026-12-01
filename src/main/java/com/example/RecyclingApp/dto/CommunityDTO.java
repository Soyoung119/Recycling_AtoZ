package com.example.RecyclingApp.dto;

import com.example.RecyclingApp.entity.CommunityEntity;
import com.example.RecyclingApp.entity.CommunityFileEntity;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class CommunityDTO {
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CommunityRequest {
        private String firstname;
        private String title;
        private String textarea;

        private List<MultipartFile> communityFile;

        public static CommunityEntity toEntity(CommunityDTO.CommunityRequest request){
            return CommunityEntity.builder()
                    .firstname(request.getFirstname())
                    .title(request.getTitle())
                    .textarea(request.getTextarea())
                    .views(0)
                    .fileAttached(false).build();

        }

        public static CommunityEntity toFileEntity(CommunityDTO.CommunityRequest request){
            CommunityEntity communityEntity = toEntity(request);
            communityEntity.setFileAttached(true);

            return communityEntity;
        }
    }
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CommunityResponse{
        private Long id;
        private String firstname;
        private String title;
        private String textarea;
        private int views;
        private LocalDateTime createdTime;
        private LocalDateTime updatedTime;

        private List<String> originalFileName;
        private List<String> storedFileName;
        private boolean fileAttached;

        public static CommunityDTO.CommunityResponse fromEntity(CommunityEntity communityEntity){
            var response = CommunityDTO.CommunityResponse.builder()
                    .id(communityEntity.getId())
                    .firstname(communityEntity.getFirstname())
                    .title(communityEntity.getTitle())
                    .textarea(communityEntity.getTextarea())
                    .views(communityEntity.getViews())
                    .createdTime(communityEntity.getCreatedTime())
                    .updatedTime(communityEntity.getUpdatedTime())
                    .fileAttached(communityEntity.isFileAttached());

            if(communityEntity.isFileAttached()){

                List<String> originalFileNameList = new ArrayList<>();
                List<String> storedFileNameList = new ArrayList<>();

                for(CommunityFileEntity communityFileEntity : communityEntity.getCommunityFileEntityList()){
                    originalFileNameList.add(communityFileEntity.getOriginalFileName());
                    storedFileNameList.add(communityFileEntity.getStoredFileName());
                }
                response.originalFileName(originalFileNameList);
                response.storedFileName(storedFileNameList);

            }
            return response.build();
        }
    }
}
