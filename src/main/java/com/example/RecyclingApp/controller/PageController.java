package com.example.RecyclingApp.controller;

import com.example.RecyclingApp.service.GoogleMapsService;
import com.example.RecyclingApp.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequiredArgsConstructor
public class PageController {
    private final MemberService memberService;
    private final GoogleMapsService googleMapsService;

    @GetMapping("/recycling/index")
    public String index(@AuthenticationPrincipal UserDetails userDetails, Model model){
        if (userDetails != null) {
            model.addAttribute("username",userDetails.getUsername());
        }
        return "index";}

    @GetMapping("/recycling/items/vapes")
    public String vapes(){
        return "items/vapes";
    }

    @GetMapping("/recycling/items/plasticBottles")
    public String plasticBottles(){
        return "items/plasticBottles";
    }

    @GetMapping("/recycling/items/paper")
    public String paper(){
        return "items/paper";}

    @GetMapping("/recycling/items/foil")
    public String foil(){
        return "items/foil";
    }

    @GetMapping("/recycling/items/cardboard")
    public String cardboard(){
        return "items/cardboard";
    }

    @GetMapping("/recycling/items/drinkCans")
    public String drinkCans(){
        return "items/drinkCans";
    }

    @GetMapping("/recycling/items/batteries")
    public String batteries() {
        return "items/batteries";
    }
    @GetMapping("/recycling/items/glass")
    public String glass(){
        return "items/glass";
    }

    @GetMapping("/recycling/items/moreItems")
    public String moreItems(){
        return "items/moreItems";
    }

    @GetMapping("/recycling/about")
    public String about(){
        return "about";
    }
}
