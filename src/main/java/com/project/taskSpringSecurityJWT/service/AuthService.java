package com.project.taskSpringSecurityJWT.service;

import com.project.taskSpringSecurityJWT.dto.ReqResData;
import com.project.taskSpringSecurityJWT.entity.MyUser;
import com.project.taskSpringSecurityJWT.enums.AuthLogEnum;
import com.project.taskSpringSecurityJWT.exception.UserNotFoundException;
import com.project.taskSpringSecurityJWT.repository.UserRepository;
import com.project.taskSpringSecurityJWT.util.JWTUtils;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@AllArgsConstructor
@Service
public class AuthService {

    private final UserRepository userRepository;

    private final AuthLogService authLogService;

    private final JWTUtils jwtUtils;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private static final int MAX_FAILED_ATTEMPTS = 5;

    public ReqResData signUp(ReqResData reqResData) {
        ReqResData response = new ReqResData();

        try {
            MyUser myUser = new MyUser();
            myUser.setName(reqResData.getName());
            myUser.setEmail(reqResData.getEmail());
            myUser.setPassword(passwordEncoder.encode(reqResData.getPassword()));
            myUser.setRole(reqResData.getRole());
            MyUser resultUser = userRepository.save(myUser);
            if (resultUser.getId() > 0) {
                response.setMyUser(myUser);
                response.setMessage("User with id: " + resultUser.getId() + " is saved");
                response.setStatusCode(200);
            }
            authLogService.logEvent(myUser.getName(), AuthLogEnum.SUCCESS_SIGN_UP, "Successfully");
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setError(e.getMessage());
            authLogService.logEvent(reqResData.getName(), AuthLogEnum.FAILED_SIGN_UP, reqResData.getError());
        }
        return response;
    }

    public ReqResData signIn(ReqResData reqResData) {
        ReqResData response = new ReqResData();

        MyUser user = userRepository.findByName(reqResData.getName())
                .orElseThrow(() -> new UserNotFoundException("User with id " +
                        userRepository.findByName(reqResData.getName()).orElseThrow().getId() + " is not founded"));

        if (user.isLocked()) {
            response.setStatusCode(403);
            response.setMessage("Account is locked");
            authLogService.logEvent(user.getName(), AuthLogEnum.ACCOUNT_LOCKED, response.getMessage());
            return response;
        }

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(reqResData.getName(), reqResData.getPassword()));

            user.setCountLoginAttempt(0);
            userRepository.save(user);
            authLogService.logEvent(user.getName(), AuthLogEnum.LOGIN_SUCCESS, "Login is successfully");

            var accessToken = jwtUtils.generateToken(user);
            var refreshToken = jwtUtils.generateRefreshToken(new HashMap<>(), user);
            response.setStatusCode(200);
            response.setToken(accessToken);
            response.setRefreshToken(refreshToken);
            response.setExpirationTime("24Hr");
            response.setMessage("Successfully");
        } catch (BadCredentialsException e){
            handleFailedLogin(reqResData.getName());
            response.setStatusCode(401);
            response.setMessage("Invalid credentials");
            authLogService.logEvent(user.getName(), AuthLogEnum.LOGIN_FAILED, response.getMessage());
        } catch (Exception e) {
            response.setStatusCode(500);
            response.setError(e.getMessage());
            authLogService.logEvent(user.getName(), AuthLogEnum.LOGIN_FAILED, "Login is failed");
        }
        return response;
    }

    public ReqResData refreshToken(ReqResData refreshTokenReq){
        ReqResData response = new ReqResData();
        String name = jwtUtils.extractUsername(refreshTokenReq.getToken());
        MyUser user = userRepository.findByName(name).orElseThrow();
        if (jwtUtils.isTokenValid(refreshTokenReq.getToken(), user)){
            var accessToken = jwtUtils.generateToken(user);
            response.setStatusCode(200);
            response.setToken(accessToken);
            response.setRefreshToken(refreshTokenReq.getToken());
            response.setExpirationTime("24Hr");
            response.setMessage("Successfully");
            authLogService.logEvent(user.getName(), AuthLogEnum.ACCESS_TOKEN_GENERATED, "Access token is generated");
        }
        response.setStatusCode(200);
        return response;
    }

    private void handleFailedLogin(String username) {
        MyUser user = userRepository.findByName(username)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        user.setCountLoginAttempt(user.getCountLoginAttempt() + 1);

        if (user.getCountLoginAttempt() >= MAX_FAILED_ATTEMPTS) {
            user.setLocked(true);
        }

        userRepository.save(user);
    }
}