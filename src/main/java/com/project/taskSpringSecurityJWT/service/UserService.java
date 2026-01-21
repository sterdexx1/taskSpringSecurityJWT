package com.project.taskSpringSecurityJWT.service;

import com.project.taskSpringSecurityJWT.entity.MyUser;
import com.project.taskSpringSecurityJWT.exception.UserExistException;
import com.project.taskSpringSecurityJWT.exception.UserIsLockException;
import com.project.taskSpringSecurityJWT.exception.UserNotFoundException;
import com.project.taskSpringSecurityJWT.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public @Nullable List<MyUser> getAllUsers() {
        return userRepository.findAll();
    }

    public @Nullable MyUser getUserById(Integer id) {
        return userRepository.findById(id).orElseThrow();
    }

    public void updateUser(MyUser myUser) {
        if (!userRepository.existsById(myUser.getId())) {
            throw new UserNotFoundException("User with id " + myUser.getId() + " is not founded");
        }
        userRepository.save(myUser);
    }

    public void addNewUser(MyUser myUser) {
        if (userRepository.findMyUserByEmail(myUser.getEmail()).isPresent()){
            throw new UserExistException("User with email " + myUser.getEmail() + " is already exist");
        }
        userRepository.save(myUser);
    }

    public void deleteUserById(Integer id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User with id " + id + " is not founded");
        }
        userRepository.deleteById(id);
    }

    public void unlockUserById(Integer id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User with id " + id + " is not founded");
        }
        if (userRepository.findById(id).orElseThrow().isAccountNonLocked()){
            throw new UserIsLockException("User with id " + id + " is not locked");
        }
        userRepository.findById(id).orElseThrow().setLocked(false);
    }
}
