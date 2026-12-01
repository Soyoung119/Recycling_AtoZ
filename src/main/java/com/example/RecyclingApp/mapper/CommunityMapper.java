//package com.example.RecyclingApp.mapper;
//
//import com.example.RecyclingApp.dto.CommunityDTO;
//import com.example.RecyclingApp.entity.CommunityEntity;
//import com.example.RecyclingApp.entity.CommunityFileEntity;
//import org.springframework.stereotype.Component;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Component
//public class CommunityMapper {
//    public static CommunityEntity toEntity(CommunityDTO communityDTO){
//        CommunityEntity communityEntity = new CommunityEntity();
//
//        communityEntity.setFirstname(communityDTO.getFirstname());
//        communityEntity.setTitle(communityDTO.getTitle());
//        communityEntity.setTextarea(communityDTO.getTextarea());
//        communityEntity.setViews(0);
//        communityEntity.setFileAttached(false);
//
//        return communityEntity;
//    }
//
//    public static CommunityEntity toFileEntity(CommunityDTO communityDTO){
//
//        CommunityEntity communityEntity = toEntity(communityDTO);
//        communityEntity.setFileAttached(true);
//
//        return communityEntity;
//    }
//
//    public static CommunityDTO toDTO(CommunityEntity communityEntity){
//        CommunityDTO communityDTO = new CommunityDTO();
//
//        communityDTO.setId(communityEntity.getId());
//        communityDTO.setFirstname(communityEntity.getFirstname());
//        communityDTO.setTitle(communityEntity.getTitle());
//        communityDTO.setTextarea(communityEntity.getTextarea());
//        communityDTO.setViews(communityEntity.getViews());
//        communityDTO.setCreatedTime(communityEntity.getCreatedTime());
//        communityDTO.setUpdatedTime(communityEntity.getUpdatedTime());
//
//        if(communityEntity.isFileAttached()){
//
//            List<String> originalFileNameList = new ArrayList<>();
//            List<String> storedFileNameList = new ArrayList<>();
//
//            for(CommunityFileEntity communityFileEntity : communityEntity.getCommunityFileEntityList()){
//                originalFileNameList.add(communityFileEntity.getOriginalFileName());
//                storedFileNameList.add(communityFileEntity.getStoredFileName());
//            }
//            communityDTO.setOriginalFileName(originalFileNameList);
//            communityDTO.setStoredFileName(storedFileNameList);
//
//        }
//        return communityDTO;
//    }
//}
