package com.example.demo.controller;

import com.example.demo.dto.UserDTO;
import com.example.demo.model.UserModel;
import com.example.demo.response.ApiResponse;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserModel>>> getAll(){
        List<UserModel> users = service.getAll();
        return ResponseEntity.ok(ApiResponse.success("Consulta exitosa",users));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserModel>> getById(@PathVariable Long id){
        return service.getById(id)
                .map(user -> ResponseEntity.ok(ApiResponse.success("Consulta exitosa", user)))
                .orElse(ResponseEntity.status(404).body(ApiResponse.error("No existe este usuario")));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserModel>> create(@Valid @RequestBody UserDTO dto){
        UserModel user = service.create(dto);
        return ResponseEntity.status(201).body(ApiResponse.success("Usuario creado con exito",user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserModel>> update(@PathVariable Long id, @Valid @RequestBody UserDTO dto){
        UserModel user = service.update(id,dto);
        return ResponseEntity.ok(ApiResponse.success("Usuario actualizado con exito",user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<UserModel>> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Usuario eliminado con exito"));
    }
}
