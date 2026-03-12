package com.example.demo.controller;


import com.example.demo.dto.TaskDTO;
import com.example.demo.model.TaskModel;
import com.example.demo.response.ApiResponse;
import com.example.demo.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<TaskModel>>> getAll() {
        return ResponseEntity.ok(ApiResponse.success("Tareas obtenidas", taskService.getAll()));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<ApiResponse<List<TaskModel>>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(ApiResponse.success("Tareas del usuario", taskService.getByUser(userId)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskModel>> getById(@PathVariable Long id) {
        return taskService.getById(id)
                .map(task -> ResponseEntity.ok(ApiResponse.success("Tarea encontrada", task)))
                .orElse(ResponseEntity.status(404).body(ApiResponse.error("Tarea no encontrada")));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TaskModel>> create(@Valid @RequestBody TaskDTO dto) {
        TaskModel task = taskService.create(dto);
        return ResponseEntity.status(201).body(ApiResponse.success("Tarea creada", task));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TaskModel>> update(@PathVariable Long id,
                                                    @Valid @RequestBody TaskDTO dto) {
        TaskModel task = taskService.update(id, dto);
        return ResponseEntity.ok(ApiResponse.success("Tarea actualizada", task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.ok(ApiResponse.success("Tarea eliminada"));
    }
}