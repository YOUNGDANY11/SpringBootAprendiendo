package com.example.demo.service;

import com.example.demo.dto.TaskDTO;
import com.example.demo.model.TaskModel;
import com.example.demo.model.UserModel;
import com.example.demo.repository.TaskRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository repository;
    private final UserRepository userRepository;


    public List<TaskModel> getAll(){
        return repository.findAll();
    }

    public List<TaskModel> getByUser(Long id_user){
        return repository.findByUser(id_user);
    }

    public Optional<TaskModel> getById(Long id){
        return repository.findById(id);
    }

    public TaskModel create(TaskDTO dto){
        UserModel user = userRepository.findById(dto.getId_user())
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
        TaskModel task = new TaskModel();
        task.setTitle(dto.getTitle());
        task.setDescripton(dto.getDescription());
        task.setStatus(dto.getStatus() != null ? dto.getStatus() : TaskModel.TaskStatus.PENDIENTE);
        task.setUser(user);
        return repository.save(task);
    }

    public TaskModel update(Long id, TaskDTO dto){
        TaskModel task = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("La tarea no existe"));
        UserModel user = userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
        task.setTitle(dto.getTitle());
        task.setDescripton(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setUser(user);
        return repository.save(task);
    }

    public void delete(Long id){
        if(!repository.existsById(id)){
            throw new RuntimeException("La tarea no existe");
        }

        repository.deleteById(id);
    }
}
