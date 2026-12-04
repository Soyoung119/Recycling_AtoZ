package com.example.RecyclingApp.dto;

import com.example.RecyclingApp.entity.CommentEntity;
import com.example.RecyclingApp.entity.CommunityEntity;
import lombok.*;

import java.time.LocalDateTime;


public class CommentDTO {
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CommentRequest{
        private String commentWriter;
        private String commentContents;


        public CommentEntity toEntity(CommunityEntity communityEntity){
            return CommentEntity.builder()
                    .commentWriter(getCommentWriter())
                    .commentContents(getCommentContents())
                    .communityEntity(communityEntity)
                    .build();
        }
    }

    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class CommentResponse{
        private Long id;
        private String commentWriter;
        private String commentContents;
        private Long communityId;
        private LocalDateTime commentCreatedTime;

        public static CommentDTO.CommentResponse fromEntity(CommentEntity commentEntity, Long communityId) {
            return CommentResponse.builder()
                    .id(commentEntity.getId())
                    .commentWriter(commentEntity.getCommentWriter())
                    .commentContents(commentEntity.getCommentContents())
                    .communityId(communityId)
                    .commentCreatedTime(commentEntity.getCreatedTime())
                    .build();
        }
    }
}
