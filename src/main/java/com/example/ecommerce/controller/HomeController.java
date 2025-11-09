package com.example.ecommerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";  // will load index.html
    }

    @GetMapping("/ home - login")
    public String login() {
        return "login"; // will load login.html
    }
}
