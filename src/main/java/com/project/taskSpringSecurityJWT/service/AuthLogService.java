package com.project.taskSpringSecurityJWT.service;

import com.project.taskSpringSecurityJWT.entity.AuthLog;
import com.project.taskSpringSecurityJWT.enums.AuthLogEnum;
import com.project.taskSpringSecurityJWT.repository.AuthLogRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class AuthLogService {

    private final AuthLogRepository authLogRepository;

    public void logEvent(String username, AuthLogEnum action, String details) {
        AuthLog log = new AuthLog();
        log.setUsername(username);
        log.setAction(action);
        log.setTimestamp(LocalDateTime.now());
        log.setDetails(details);

        authLogRepository.save(log);
    }
}
