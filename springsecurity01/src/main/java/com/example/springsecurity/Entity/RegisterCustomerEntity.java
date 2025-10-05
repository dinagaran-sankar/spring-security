package com.example.springsecurity.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "customer")
@Setter
@Getter
public class RegisterCustomerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "customer_id")
    private Long id;
    @Column(name = "name",nullable = false)
    private String name;
    @Column(name = "email",nullable = false)
    private String email;
    @Column(name="mobile_number",nullable = false)
    private String mobileNumber;
    @Column(name = "pwd",nullable = false)
    private String password;
    @Column(name = "role",nullable = false)
    private String role;
    @Column(name="create_dt")
    @JsonIgnore
    private Date createDate;

    @OneToMany(mappedBy = "registerCustomerEntity",fetch = FetchType.EAGER)
    private Set<Authority> authorities;
}
