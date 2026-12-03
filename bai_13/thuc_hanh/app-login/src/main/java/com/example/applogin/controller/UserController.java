package com.example.applogin.controller;

import com.example.applogin.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class UserController {
    @GetMapping
    public String index(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }
    @PostMapping("/doLogin")
    public String doLogin(@ModelAttribute("user") User user, Model model) {
        model.addAttribute("user", user);
        return "dashboard";
    }
}
