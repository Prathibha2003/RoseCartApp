package com.rosecart.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() { return "redirect:/login.html"; }

    @GetMapping("/admin")
    public String admin() { return "redirect:/admin-home.html"; }

    @GetMapping("/shop")
    public String shop() { return "redirect:/shop.html"; }
}