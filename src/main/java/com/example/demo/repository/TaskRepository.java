package com.example.demo.repository;

import com.example.demo.model.TaskModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TaskRepository extends JpaRepository<TaskModel,Long> {
    Optional<TaskModel> findByIdUser(Long id_user);
}
