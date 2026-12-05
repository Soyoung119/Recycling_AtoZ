package com.example.RecyclingApp.controller;

import com.example.RecyclingApp.dto.MemberDTO;
import com.example.RecyclingApp.service.MemberService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;
import java.util.List;

@Controller
@Slf4j
@RequiredArgsConstructor
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/recycling/articles/signup")
    public String signupForm(){
        return "articles/signup";
    }

    @PostMapping("/recycling/articles/create")
    public String signup(@ModelAttribute MemberDTO.MemberRequest request){
        System.out.println(request.toString());
        memberService.save(request);
        return "articles/signin";
    }

    @GetMapping("/recycling/articles/signin")
    public String signinForm(){
        return "articles/signin";
    }

    @GetMapping("/recycling/articles/update")
    public String updateForm(@AuthenticationPrincipal UserDetails userDetails, Model model){
        String emailAddress = userDetails.getUsername();
        MemberDTO.MemberResponse response = memberService.updateForm(emailAddress);
        model.addAttribute("updateMember", response);
        return "articles/update";
    }

    @PostMapping("/recycling/articles/update/{id}")
    public String update(@PathVariable Long id, @ModelAttribute MemberDTO.MemberRequest request){
        memberService.update(id, request);
        return "redirect:/recycling/articles//list/" + id;
    }

    @GetMapping("/recycling/articles/admin/list")
    public String findAll(Model model){
        List<MemberDTO.MemberResponse> memberList = memberService.findAll();
        model.addAttribute("memberList", memberList);
        return "articles/list";
    }

    @GetMapping("/recycling/articles/list/{id}")
    public String findById(@PathVariable Long id,Model model, Authentication authentication){
        MemberDTO.MemberResponse response = memberService.findById(id);
        if (!response.getEmailAddress().equals(authentication.getName())) {
            throw new AccessDeniedException("Access denied.");
        }
        model.addAttribute("member", response);
        return "articles/detail";
    }

    @PostMapping("/recycling/articles/delete/{id}")
    public String delete(
            @PathVariable Long id,
            RedirectAttributes rttr,
            Authentication authentication,
            HttpServletRequest request,
            HttpServletResponse response) {

        memberService.deleteById(id);
        SecurityContextLogoutHandler logoutHandler = new SecurityContextLogoutHandler();
        logoutHandler.logout(request, response, authentication);
        rttr.addFlashAttribute("msg", "Your account has been successfully deleted!");

        return "redirect:/recycling/articles/signin";
    }
}