package com.example.RecyclingApp.controller;

import com.example.RecyclingApp.dto.CommentDTO;
import com.example.RecyclingApp.dto.CommunityDTO;
import com.example.RecyclingApp.dto.MemberDTO;
import com.example.RecyclingApp.entity.MemberEntity;
import com.example.RecyclingApp.repository.MemberRepository;
import com.example.RecyclingApp.service.CommentService;
import com.example.RecyclingApp.service.CommunityService;
import com.example.RecyclingApp.service.MemberService;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.lang.reflect.Member;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/recycling/community")
public class CommunityController {
    private final CommunityService communityService;
    private final CommentService commentService;
    private final MemberRepository memberRepository;
    private final MemberService memberService;

    @GetMapping("/create")
    public String saveForm(Authentication authentication, Model model){
        String email = authentication.getName();
        var member = memberRepository.findByEmailAddress(email)
                .orElseThrow(()-> new IllegalArgumentException("User not found"));
        model.addAttribute("firstname", member.getFirstname());
        return "community/create";
    }

    @PostMapping("/create")
    public String save(@ModelAttribute CommunityDTO.CommunityRequest request,
                       Authentication authentication) throws IOException {
        String email = authentication.getName();
        var memberEntity = memberRepository.findByEmailAddress(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        communityService.save(request, memberEntity);
        return "redirect:/recycling/community";
    }

    @GetMapping("/{id}")
    public String findById(@PathVariable Long id, Model model,
                           @PageableDefault(page=1) Pageable pageable,
                           Authentication authentication){
        communityService.updateViews(id);
        CommunityDTO.CommunityResponse response = communityService.findById(id);
        List<CommentDTO.CommentResponse> commentDTOList = commentService.findAll(id);
        boolean isWriter = false;
        if (authentication != null
                && !(authentication instanceof AnonymousAuthenticationToken)) {
            String email = authentication.getName();
            var member = memberRepository.findByEmailAddress(email)
                    .orElseThrow(() -> new IllegalArgumentException("User not found"));
            isWriter = communityService.isWriter(id, member.getId());
            model.addAttribute("firstname",member.getFirstname());
        }

        model.addAttribute("commentList", commentDTOList);
        model.addAttribute("community", response);
        model.addAttribute("page", pageable.getPageNumber());
        model.addAttribute("isWriter", isWriter);

        return "community/detail";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model,
                           Authentication authentication){
        CommunityDTO.CommunityResponse response = communityService.findById(id);

        String email = authentication.getName();
        var member = memberRepository.findByEmailAddress(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Boolean isWriter = communityService.isWriter(id, member.getId());

        if (!isWriter) {
            throw new IllegalArgumentException("You are not the author of this post");
        }

        model.addAttribute("communityEdit", response);
        return "community/edit";
    }

    @PostMapping("/edit/{id}")
    public String edit(@PathVariable Long id, @ModelAttribute CommunityDTO.CommunityRequest request) {
        communityService.edit(id, request);
        return "redirect:/recycling/community/" + id;
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id, Model model,
                         Authentication authentication){
        CommunityDTO.CommunityResponse response = communityService.findById(id);

        String email = authentication.getName();
        var member = memberRepository.findByEmailAddress(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        Boolean isWriter = communityService.isWriter(id, member.getId());

        if (!isWriter) {
            throw new IllegalArgumentException("You are not the author of this post");
        }

        communityService.delete(id);
        return "redirect:/recycling/community";
    }

    @GetMapping("")
    public String paging(@PageableDefault(page = 1) Pageable pageable, Model model){
//        pageable.getPageNumber();
        Page<CommunityDTO.CommunityResponse> communityList = communityService.paging(pageable);
        int blockLimit = 3;
        int startPage = (((int)(Math.ceil((double)pageable.getPageNumber() / blockLimit)))-1) * blockLimit + 1;
        int endPage = ((startPage + blockLimit -1) < communityList.getTotalPages()) ? startPage + blockLimit - 1 : communityList.getTotalPages();

        model.addAttribute("communityList", communityList);
        model.addAttribute("startPage", startPage);
        model.addAttribute("endPage", endPage);
        return "community/paging";
    }
}
