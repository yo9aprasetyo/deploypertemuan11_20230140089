package com.deploy.pertemuan11.controller;

import com.deploy.pertemuan11.model.Profile;
import com.deploy.pertemuan11.model.User;
import com.deploy.pertemuan11.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final AuthService authService;

    @GetMapping("/home")
    public String homePage(Model model) {
        User loggedInUser = authService.getLoggedInUser();
        Profile profile = loggedInUser.getProfile();

        model.addAttribute("user", loggedInUser);
        model.addAttribute("profile", profile);

        return "home";
    }
}