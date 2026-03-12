package com.example.demo.repository;

import com.example.demo.model.TaskModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<TaskModel,Long> {
    List<TaskModel> findByUser(Long id_user);
}
