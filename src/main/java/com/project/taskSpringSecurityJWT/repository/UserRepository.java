package com.project.taskSpringSecurityJWT.repository;

import com.project.taskSpringSecurityJWT.entity.MyUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<MyUser, Integer> {
    Optional<MyUser> findByName(String name);

    Optional<MyUser> findMyUserByEmail(String email);
}
