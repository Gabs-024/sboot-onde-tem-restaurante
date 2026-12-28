package com.fiap.ondetemrestaurante.repository;

import com.fiap.ondetemrestaurante.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

    boolean existsByLogin(String login);

    List<User> findByNameContainingIgnoreCaseOrderByName(String name);

    boolean existsByEmailAndIdNot(String email, Long id);

    boolean existsByLoginAndIdNot(String login, Long id);
}
