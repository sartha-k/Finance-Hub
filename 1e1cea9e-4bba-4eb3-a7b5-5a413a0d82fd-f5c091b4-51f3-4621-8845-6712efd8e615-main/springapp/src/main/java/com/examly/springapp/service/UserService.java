package com.examly.springapp.service;

import com.examly.springapp.exceptions.UserAlreadyExistsException;
import com.examly.springapp.model.LoginDTO;
import com.examly.springapp.model.User;

public interface UserService {
    public User register(User user) throws UserAlreadyExistsException;
    public LoginDTO login(LoginDTO loginRequest);
   
}
