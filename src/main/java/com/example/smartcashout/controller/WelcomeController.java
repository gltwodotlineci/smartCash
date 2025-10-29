package com.example.smartcashout.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class WelcomeController {

    @GetMapping("/")
    public String showWelcomePage(Model model) {
        model.addAttribute("appName", "SmartCashOut");
        return "welcome"; // returns welcome.html from templates folder
    }
}
