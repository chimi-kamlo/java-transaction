package com.transaction.controllers;

import com.transaction.entities.UserEntity;
import com.transaction.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "users")
public class User {
private final UserService userService;

    public User(UserService userService) {
        this.userService = userService;
    }


    @PostMapping
    public String create(@RequestBody UserEntity user){
        this.userService.create(user);
        return "enregistré avec succes";
    }

    @GetMapping
    public List<UserEntity> getAllUser(){
        return this.userService.getAllUser();
    }
}
