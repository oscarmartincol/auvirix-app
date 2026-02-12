package com.oscarmartincol.Auvirix.service;

import com.oscarmartincol.Auvirix.domain.Account;
import com.oscarmartincol.Auvirix.repository.AccountRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public Account create(Account account){
        return accountRepository.save(account);
    }

    public List<Account> findAll() {
        return accountRepository.findAll();
    }
}
