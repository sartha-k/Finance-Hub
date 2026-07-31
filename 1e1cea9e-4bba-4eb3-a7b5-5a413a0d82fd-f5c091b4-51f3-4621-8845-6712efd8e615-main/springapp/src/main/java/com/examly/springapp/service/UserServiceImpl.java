package com.examly.springapp.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.examly.springapp.config.JwtUtil;
import com.examly.springapp.exceptions.InvalidCredentialsException;
import com.examly.springapp.exceptions.UserAlreadyExistsException;
import com.examly.springapp.exceptions.UserNotFoundException;
import com.examly.springapp.model.LoginDTO;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo usr;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public User register(User user) {

        User existingUser = usr.findByEmail(user.getEmail());

        if (existingUser != null) {
            throw new UserAlreadyExistsException(
                    "User with the same email already exists"
            );
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        return usr.save(user);
    }

    @Override
    public LoginDTO login(LoginDTO loginRequest) {

        User user = usr.findByEmail(loginRequest.getEmail());

        if (user == null) {
            throw new UserNotFoundException(
                    "User not found with email: "
                            + loginRequest.getEmail()
            );
        }

        boolean passwordMatches = passwordEncoder.matches(
                loginRequest.getPassword(),
                user.getPassword()
        );

        if (!passwordMatches) {
            throw new InvalidCredentialsException(
                    "Invalid email or password"
            );
        }

        String token = jwtUtil.generateToken(user.getEmail());

        LoginDTO response = new LoginDTO();
        response.setUserId(user.getUserId());
        response.setEmail(user.getEmail());
        response.setToken(token);
        response.setUserRole(user.getUserRole());
        response.setUsername(user.getUsername());
        return response;
    }
}