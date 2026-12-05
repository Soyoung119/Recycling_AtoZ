package com.example.RecyclingApp.service;

import com.example.RecyclingApp.dto.CommunityDTO;
import com.example.RecyclingApp.entity.CommunityEntity;
import com.example.RecyclingApp.entity.CommunityFileEntity;
import com.example.RecyclingApp.entity.MemberEntity;
import com.example.RecyclingApp.repository.CommunityFileRepository;
import com.example.RecyclingApp.repository.CommunityRepository;
import com.example.RecyclingApp.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.transaction.annotation.Transactional;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class CommunityService {
    private final CommunityRepository communityRepository;
    private final CommunityFileRepository communityFileRepository;

    public void save(CommunityDTO.CommunityRequest request, MemberEntity memberEntity) throws IOException {
        boolean hasFile = request.getCommunityFile() != null
                && request.getCommunityFile().stream()
                .anyMatch(file -> !file.isEmpty());

        if (!hasFile) {
            CommunityEntity communityEntity = CommunityDTO.CommunityRequest.toEntity(request);
            communityEntity.setMemberEntity(memberEntity);
            communityRepository.save(communityEntity);
        } else{
            CommunityEntity communityEntity = CommunityDTO.CommunityRequest.toFileEntity(request);
            communityEntity.setMemberEntity(memberEntity);
            CommunityEntity community = communityRepository.save(communityEntity);
            for(MultipartFile communityFile: request.getCommunityFile()) {
                String originalFilename = communityFile.getOriginalFilename();
                String storedFileName = System.currentTimeMillis() + "" + originalFilename;
                String savePath = "/Users/soyoungahn/Documents/Final Project/RecylingApp/src/main/resources/static/userUploaded/" + storedFileName;
                communityFile.transferTo(new File(savePath));
                CommunityFileEntity communityFileEntity = CommunityFileEntity.toCommunityFileEntity(community, originalFilename, storedFileName);
                communityFileRepository.save(communityFileEntity);
            }
        }
    }

    @Transactional
    public List<CommunityDTO.CommunityResponse> findAll() {
        List<CommunityEntity> communityEntityList = communityRepository.findAll();
        List<CommunityDTO.CommunityResponse> communityDTOList = new ArrayList<>();
        for(CommunityEntity communityEntity: communityEntityList){
            communityDTOList.add(CommunityDTO.CommunityResponse.fromEntity(communityEntity));
        }
        return communityDTOList;
    }

    @Transactional
    public void updateViews(Long id) {
        communityRepository.updateViews(id);
    }

    @Transactional
    public CommunityDTO.CommunityResponse findById(Long id) {
        CommunityEntity communityEntity = communityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        return CommunityDTO.CommunityResponse.fromEntity(communityEntity);
    }

    public boolean isWriter(Long communityId, Long userId){
        CommunityEntity communityEntity = communityRepository.findById(communityId)
                .orElseThrow(() -> new IllegalArgumentException("Post not found"));
        Long writerId = communityEntity.getMemberEntity().getId();

        return writerId.equals(userId);
    }

    @Transactional
    public CommunityDTO.CommunityResponse edit(Long id, CommunityDTO.CommunityRequest request) {
        CommunityEntity communityEntity = communityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        communityEntity.setTitle(request.getTitle());
        communityEntity.setTextarea(request.getTextarea());
        communityRepository.save(communityEntity);

        return CommunityDTO.CommunityResponse.fromEntity(communityEntity);
    }

    public void delete(Long id) {
        communityRepository.deleteById(id);
    }

    public Page<CommunityDTO.CommunityResponse> paging(Pageable pageable) {
        int page = pageable.getPageNumber() -1;
        int pageLimit = 5;
        Page<CommunityEntity> communityEntities =
        communityRepository.findAll(PageRequest.of(page,pageLimit,Sort.by(Sort.Direction.DESC,"id")));

        System.out.println("communityEntities.getContent() = " + communityEntities.getContent());
        System.out.println("communityEntities.getTotalElements() = " + communityEntities.getTotalElements());
        System.out.println("communityEntities.getNumber() = " + communityEntities.getNumber());
        System.out.println("communityEntities.getTotalPages() = " + communityEntities.getTotalPages());
        System.out.println("communityEntities.getSize() = " + communityEntities.getSize());
        System.out.println("communityEntities.hasPrevious() = " + communityEntities.hasPrevious());
        System.out.println("communityEntities.isFirst() = " + communityEntities.isFirst());
        System.out.println("communityEntities.isLast() = " + communityEntities.isLast());

        Page<CommunityDTO.CommunityResponse> responses = communityEntities.map(CommunityDTO.CommunityResponse::fromEntity);
        return responses;
    }
}
