package com.example.springsecurity.SecurityConfig;


import com.example.springsecurity.Entity.RegisterCustomerEntity;
import com.example.springsecurity.Repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerUserRegisterSecurityConfig implements UserDetailsService {

    private final CustomerRepository customerRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        RegisterCustomerEntity registerCustomerEntity = customerRepository.findByName(username).orElseThrow(
                () -> new UsernameNotFoundException("user details not found " + username));

        List<SimpleGrantedAuthority> simpleGrantedAuthorities = registerCustomerEntity.getAuthorities().stream()
                .map(authority -> new SimpleGrantedAuthority(authority.getName()))
                .collect(Collectors.toList());
        //Collection<GrantedAuthority> simpleGrantedAuthorities = List.of(new SimpleGrantedAuthority(registerCustomerEntity.getRole()));

        User user = new User(registerCustomerEntity.getName(), registerCustomerEntity.getPassword(),simpleGrantedAuthorities);

        return user;
    }


}
