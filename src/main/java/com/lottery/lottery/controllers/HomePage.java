package com.lottery.lottery.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomePage {
    @GetMapping("/")
    public String home() {
        return "redirect:/lottery.html";
    }
}
