package com.oscarmartincol.Auvirix.repository;

import com.oscarmartincol.Auvirix.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
