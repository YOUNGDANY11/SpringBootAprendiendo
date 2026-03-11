package com.example.demo.service;

import com.example.demo.model.UserModel;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService (UserRepository repository){
        this.repository = repository;
    }

    public List<UserModel> getAll(){
        return repository.findAll();
    }

    Optional<UserModel> getById(Long id){
        return repository.findById(id);
    }
}
