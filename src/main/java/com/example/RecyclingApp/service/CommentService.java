package com.example.RecyclingApp.service;

import com.example.RecyclingApp.dto.CommentDTO;
import com.example.RecyclingApp.entity.CommentEntity;
import com.example.RecyclingApp.entity.CommunityEntity;
import com.example.RecyclingApp.repository.CommentRepository;
import com.example.RecyclingApp.repository.CommunityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.core.support.RepositoryMethodInvocationListener;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final CommunityRepository communityRepository;

    public void save(Long communityId, CommentDTO.CommentRequest request){
        CommunityEntity communityEntity= communityRepository.findById(communityId)
                .orElseThrow(() -> new IllegalArgumentException("Post not found"));
        CommentEntity commentEntity = request.toEntity(communityEntity);
        commentRepository.save(commentEntity);
    }

    public List<CommentDTO.CommentResponse> findAll(Long communityId) {
        CommunityEntity communityEntity = communityRepository.findById(communityId)
                .orElseThrow(() -> new IllegalArgumentException("Post not found"));
        List<CommentEntity> commentEntityList = commentRepository.findAllByCommunityEntityOrderByIdDesc(communityEntity);
        List<CommentDTO.CommentResponse> commentList = new ArrayList<>();
        for (CommentEntity commentEntity : commentEntityList) {
            CommentDTO.CommentResponse response = CommentDTO.CommentResponse.fromEntity(commentEntity, communityId);
            commentList.add(response);
        }
        return commentList;
    }
}
