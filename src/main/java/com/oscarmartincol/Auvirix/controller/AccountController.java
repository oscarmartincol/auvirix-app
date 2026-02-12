package com.oscarmartincol.Auvirix.controller;

import com.oscarmartincol.Auvirix.domain.Account;
import com.oscarmartincol.Auvirix.service.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;

@RequestMapping("/api/accounts")
@AllArgsConstructor
@RestController
public class AccountController {

    private final AccountService service;

    @PostMapping
    public Account create(@RequestBody Account account) {
        return service.create(account);
    }

    @GetMapping
    public List<Account> findAll() {
        return service.findAll();
    }
}
