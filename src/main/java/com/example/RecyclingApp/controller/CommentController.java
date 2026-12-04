package com.example.RecyclingApp.controller;

import com.example.RecyclingApp.dto.CommentDTO;
import com.example.RecyclingApp.entity.CommentEntity;
import com.example.RecyclingApp.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/recycling/community")
public class CommentController {
    private final CommentService commentService;

    @PostMapping("/{communityId}")
    public String save(@PathVariable Long communityId, @ModelAttribute CommentDTO.CommentRequest request) {
        commentService.save(communityId, request);
        return "redirect:/recycling/community/" + communityId;
    }
}
