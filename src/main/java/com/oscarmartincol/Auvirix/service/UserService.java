package com.oscarmartincol.Auvirix.service;

import com.oscarmartincol.Auvirix.domain.User;
import com.oscarmartincol.Auvirix.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository repository;

    public User register(User user){
        return repository.save(user);
    }

    public List<User> findAll(){
        return repository.findAll();
    }
}
