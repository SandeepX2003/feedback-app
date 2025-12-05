package com.example.feedback.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String index() {
        return "index"; // returns src/main/resources/templates/index.html
    }

    @GetMapping("/list")
    public String listPage() {
        return "list"; // returns src/main/resources/templates/list.html
    }
}

