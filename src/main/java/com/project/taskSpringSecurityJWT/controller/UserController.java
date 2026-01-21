package com.project.taskSpringSecurityJWT.controller;

import com.project.taskSpringSecurityJWT.entity.MyUser;
import com.project.taskSpringSecurityJWT.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    @GetMapping("/user")
    public ResponseEntity<List<MyUser>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<MyUser> getUserById(@PathVariable Integer id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PutMapping("/moderator")
    public ResponseEntity<String> updateUser(@RequestBody MyUser myUser) {
        userService.updateUser(myUser);
        return new ResponseEntity<>("User with id " + myUser.getId() + " is updated", HttpStatus.OK);
    }

    @PostMapping("/admin")
    public ResponseEntity<String> addNewUser(@RequestBody MyUser myUser) {
        userService.addNewUser(myUser);
        return new ResponseEntity<>("User with id " + myUser.getId() + " is saved", HttpStatus.OK);
    }

    @DeleteMapping("/admin/{id}")
    public ResponseEntity<String> deleteUserById(@PathVariable Integer id) {
        userService.deleteUserById(id);
        return new ResponseEntity<>("User with id " + id + " is deleted", HttpStatus.OK);
    }

    @PutMapping("/admin/unlock/{id}")
    public ResponseEntity<String> unlockUserById(@PathVariable Integer id) {
        userService.unlockUserById(id);
        return new ResponseEntity<>("User with id " + id + " is unlocked", HttpStatus.OK);
    }
}
