package com.oscarmartincol.Auvirix.repository;

import com.oscarmartincol.Auvirix.domain.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
