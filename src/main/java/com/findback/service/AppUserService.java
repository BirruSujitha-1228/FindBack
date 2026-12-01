package com.findback.service;

import com.findback.dto.LoginRequest;
import com.findback.dto.RegisterRequest;

public interface AppUserService {

    String registerUser(RegisterRequest request);
    String loginUser(LoginRequest request);

}