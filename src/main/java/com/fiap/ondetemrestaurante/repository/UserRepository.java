package com.fiap.ondetemrestaurante.repository;

import com.fiap.ondetemrestaurante.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    boolean existsByLogin(String login);
}
