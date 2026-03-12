package com.example.demo.service;

import com.example.demo.dto.UserDTO;
import com.example.demo.model.UserModel;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository repository;

    public List<UserModel> getAll(){
        return repository.findAll();
    }

    public Optional<UserModel> getById(Long id){
        return repository.findById(id);
    }

    public UserModel create(UserDTO dto){
        if(repository.existsByEmail(dto.getEmail())){
            throw new RuntimeException("Ya existe un usuario con este correo");
        }

        UserModel user = new UserModel();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return repository.save(user);
    }

    public UserModel update(Long id, UserDTO dto){
        UserModel user = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        return repository.save(user);
    }

    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("Usuario no encontrado");
        }

        repository.deleteById(id);
    }
}
