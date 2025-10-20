package com.example.securitydemo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class HomeController {

    @GetMapping("/")
    @ResponseBody
    public String index() {
        return "<h2>Welcome! <a href='/home'>Home</a> | <a href='/admin'>Admin</a></h2>";
    }

    @GetMapping("/home")
    @ResponseBody
    public String home() {
        return "<h3>Home Page (Accessible to all logged-in users)</h3>";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    @ResponseBody
    public String admin() {
        return "<h3>Admin Page (Only ADMIN can access)</h3>";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
