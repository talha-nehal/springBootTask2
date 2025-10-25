package com.example.demo.controller;

import com.example.demo.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    @GetMapping("/users")
    public List<User> getUsers(){
        List<User> users = new ArrayList<>();

        users.add(new User(1, "Ahmed"));
        users.add(new User(2, "Bilal"));
        users.add(new User(3, "Nadeem"));

        return users;

    };
}
