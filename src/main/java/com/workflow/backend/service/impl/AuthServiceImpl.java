package com.workflow.backend.service.impl;

import com.workflow.backend.entity.User;
import com.workflow.backend.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Override
    public User register(User user) {
        // Ici tu peux juste retourner user pour tester
        return user;
    }

    @Override
    public User login(String email, String password) {
        // Pour l'instant tu peux retourner null ou user fictif
        return null;
    }
}