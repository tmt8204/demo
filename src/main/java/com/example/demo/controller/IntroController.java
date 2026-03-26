package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.demo.model.Profile;

@Controller
public class IntroController {

    @GetMapping("/")
    public String showIntro(Model model) {
        Profile profile = new Profile(
                "Nguyen Van A",
                "Java Developer",
                "nguyenvana@example.com",
                "Toi la mot lap trinh vien Java, yeu thich xay dung ung dung web bang Spring Boot."
        );

        model.addAttribute("profile", profile);
        return "intro";
    }
}
