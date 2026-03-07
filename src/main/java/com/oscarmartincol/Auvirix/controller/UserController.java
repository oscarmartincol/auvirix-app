package com.oscarmartincol.Auvirix.controller;

import com.oscarmartincol.Auvirix.domain.User;
import com.oscarmartincol.Auvirix.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public User signUp(@RequestBody User user){
        return service.register(user);
    }

    @GetMapping
    public List<User> findAll() {
        return service.findAll();
    }
}
