package com.project.taskSpringSecurityJWT.repository;

import com.project.taskSpringSecurityJWT.entity.AuthLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthLogRepository extends JpaRepository<AuthLog, Integer> {
}
