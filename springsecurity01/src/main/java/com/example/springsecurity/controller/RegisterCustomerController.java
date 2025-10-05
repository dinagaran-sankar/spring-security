package com.example.springsecurity.controller;

import com.example.springsecurity.Entity.RegisterCustomerEntity;
import com.example.springsecurity.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@RequiredArgsConstructor
public class RegisterCustomerController {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/registerUser")
    public ResponseEntity<String> registerCustomer(@RequestBody RegisterCustomerEntity registerCustomerEntity)
    {
        try{
            String encode = passwordEncoder.encode(registerCustomerEntity.getPassword());
            registerCustomerEntity.setPassword(encode);
            registerCustomerEntity.setCreateDate(new Date(System.currentTimeMillis()));
            customerRepository.save(registerCustomerEntity);

            if (registerCustomerEntity.getId()>0)
            {
                return ResponseEntity.status(HttpStatus.CREATED)
                        .body("Customer Registration successfully created ");
            }
            else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("Customer Registration failed ");
            }
        }
        catch (Exception e)
        {
             return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Customer Registration is failed " + e.getMessage());
        }
    }

}
