package com.workflow.backend.service;

import com.workflow.backend.entity.User;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {

    User register(User user);

    User login(String email, String password);

}