package com.example.RecyclingApp.dto;

import com.example.RecyclingApp.entity.MemberEntity;
import lombok.*;

public class MemberDTO {
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class MemberRequest {
        private String firstname;
        private String lastname;
        private String emailAddress;
        private String password;
        private String confirmPassword;
        private String city;
        private String county;

        public static MemberEntity toEntity(MemberDTO.MemberRequest request) {
            return MemberEntity.builder()
                    .firstname(request.getFirstname())
                    .lastname(request.getLastname())
                    .emailAddress(request.getEmailAddress())
                    .password(request.getPassword())
                    .city(request.getCity())
                    .county(request.getCounty()).build();
        }
    }
    @Data
    @Builder
    @AllArgsConstructor
    @NoArgsConstructor
    public static class MemberResponse {
        private Long id;
        private String firstname;
        private String lastname;
        private String emailAddress;
        private String city;
        private String county;

        public static MemberDTO.MemberResponse fromEntity(MemberEntity memberEntity){
            return MemberDTO.MemberResponse.builder()
                    .id(memberEntity.getId())
                    .firstname(memberEntity.getFirstname())
                    .lastname(memberEntity.getLastname())
                    .emailAddress(memberEntity.getEmailAddress())
                    .city(memberEntity.getCity())
                    .county(memberEntity.getCounty()).build();
        }
    }
}