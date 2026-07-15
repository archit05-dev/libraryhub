package com.archit.libraryhub.service;

import com.archit.libraryhub.dto.LoginRequest;
import com.archit.libraryhub.dto.UserRegistrationRequest;
import com.archit.libraryhub.entity.User;
import com.archit.libraryhub.enums.Role;

import com.archit.libraryhub.repository.UserRepository;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void registerUser(UserRegistrationRequest request){

        if(userRepository.existsByEmail(request.getEmail()))
        {
            throw new RuntimeException("Email already exists");
        }

        User user=new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(Role.MEMBER);

        userRepository.save(user);

    }

    public void loginUser(LoginRequest request){

    }


}