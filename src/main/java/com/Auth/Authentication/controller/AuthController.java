package com.Auth.Authentication.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Auth.Authentication.Services.UserService;
import com.Auth.Authentication.model.User;

@RestController
@RequestMapping("/Home")
public class AuthController {
@Autowired

    private UserService userservice;

    // http://localhost:8080/Home/user

    @GetMapping("/user")
    public List<User> getUser(){

System.out.println("getting user");
return userservice.getUsers();
    }
    

}

    