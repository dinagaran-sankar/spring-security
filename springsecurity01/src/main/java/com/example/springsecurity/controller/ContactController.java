package com.example.springsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ContactController {

    @GetMapping("/contact")
   // @PreFilter("filterObject.contactName!=Test")
   // @PostFilter("filterObject.contactName!=Test")
    public String contactDetails()
    {
        return "bank contact details";
    }
}
