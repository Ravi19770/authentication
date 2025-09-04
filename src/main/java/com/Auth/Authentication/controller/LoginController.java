package com.Auth.Authentication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Auth.Authentication.model.JwtRequest;
import com.Auth.Authentication.model.JwtRespond;
import com.Auth.Authentication.security.JwtHelper;

@RestController
@RequestMapping("/auth")
public class LoginController {

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtHelper jwtHelper;

    @PostMapping("/login")
    public ResponseEntity<JwtRespond> login(@RequestBody JwtRequest request) {
        // 1. Authenticate user
        this.doAuthenticate(request.getEmail(), request.getPassword());

        // 2. Load user details
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());

        // 3. Generate JWT token
        String token = jwtHelper.generateToken(userDetails);

        // 4. Send response
        JwtRespond response = new JwtRespond(token, "Login Success");
        return ResponseEntity.ok(response);
    }

    private void doAuthenticate(String email, String password) {
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(email, password);

        try {
            authenticationManager.authenticate(authentication);
        } catch (BadCredentialsException e) {
            throw new RuntimeException("Invalid Username or Password !!");
        }
    }
}
