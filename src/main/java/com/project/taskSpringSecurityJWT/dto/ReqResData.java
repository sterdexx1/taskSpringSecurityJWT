package com.project.taskSpringSecurityJWT.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.project.taskSpringSecurityJWT.entity.MyUser;
import com.project.taskSpringSecurityJWT.enums.UserRoleEnum;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ReqResData {

    private int statusCode;

    private String name;
    private String password;
    private String email;
    private UserRoleEnum role;

    private String error;
    private String message;
    private String expirationTime;
    private String token;
    private String refreshToken;
    private MyUser myUser;
}
