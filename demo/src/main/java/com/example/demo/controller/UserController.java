package com.example.demo.controller;

import com.example.demo.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    @GetMapping("/users")
    public List<User> getUsers(){
        List<User> users = new ArrayList<>();

        users.add(new User(1, "Ahmed", "Jahanzeb"));
        users.add(new User(2, "Bilal", "Azeem"));
        users.add(new User(3, "Nadeem", "Khan"));

        return users;

    }

    @GetMapping("/userDetails/{id}/{name}/{lastName}")
    public User getUserByPath(@PathVariable("id") int userID, @PathVariable("name") String name, @PathVariable("lastName") String lastName){
        User user2 = new User(userID, name, lastName);

        return user2;
    }

}
