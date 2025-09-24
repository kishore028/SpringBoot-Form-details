package com.example.work.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.work.model.User;
import com.example.work.repository.UserRepository;

@Service
public class FormService {
    private final UserRepository repo;

    public FormService(UserRepository repo) {
        this.repo = repo;
    }

    public void saveUser(User user) {
        repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }
}