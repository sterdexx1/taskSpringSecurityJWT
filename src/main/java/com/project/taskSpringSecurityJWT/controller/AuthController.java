package com.project.taskSpringSecurityJWT.controller;

import com.project.taskSpringSecurityJWT.dto.ReqResData;
import com.project.taskSpringSecurityJWT.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<ReqResData> signUp(@RequestBody ReqResData signUpReq){
        return ResponseEntity.ok(authService.signUp(signUpReq));
    }

    @PostMapping("/signin")
    public ResponseEntity<ReqResData> signIn(@RequestBody ReqResData signInReq){
        return ResponseEntity.ok(authService.signIn(signInReq));
    }

    @PostMapping("/refresh")
    public ResponseEntity<ReqResData> refreshToken(@RequestBody ReqResData refreshTokenReq){
        return ResponseEntity.ok(authService.refreshToken(refreshTokenReq));
    }
}
