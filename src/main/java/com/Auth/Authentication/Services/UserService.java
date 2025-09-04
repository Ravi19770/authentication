package com.Auth.Authentication.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.Auth.Authentication.model.User;

@Service
public class UserService {

    public List<User> store=new ArrayList<>();
    
public UserService(){
    store.add(new User(UUID.randomUUID().toString(),"Abhishek Upadhyay","abhishek@dev.in"));
    store.add(new User(UUID.randomUUID().toString(),"Ankit Upadhyay","ankit@dev.in"));
    store.add(new User(UUID.randomUUID().toString(),"Harsh Upadhyay","harsh@dev.in"));
    store.add(new User(UUID.randomUUID().toString(),"Ankur Upadhyay","ankur@dev.in"));
}
public List<User>getUsers(){
    return this.store;
}
   
    }

   
