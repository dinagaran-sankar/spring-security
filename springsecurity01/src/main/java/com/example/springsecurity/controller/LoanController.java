package com.example.springsecurity.controller;

import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoanController {

    @GetMapping("/loans")
    //@PreAuthorize("hasRole('ACTION_USER')")
    @PostAuthorize("hasRole('USER')")
    public String loanDetails()
    {
        return "customer loans details";
    }
}
