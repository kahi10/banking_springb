package com.example.banking.infrastructure.driving.rest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class WebController {

    @GetMapping("/index")
    public String showClients() {
        return "index";
    }

    @GetMapping("/clients/{id}")
    public String showAccounts(@PathVariable("id") String id, Model model) {
        model.addAttribute("id", id);
        return "accounts";
    }

    @GetMapping("/accounts")
    public String clientAccounts() {
        return "accounts";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/stocks")
    public String stocks() {
        return "stocks";
    }
}
