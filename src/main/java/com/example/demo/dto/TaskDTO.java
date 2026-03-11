package com.example.demo.dto;

import com.example.demo.model.TaskModel;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskDTO {

    @NotBlank(message = "El titulo es requerido")
    @Size(min = 3, max = 100)
    private String title;

    @Size(max = 255, message = "La descripcion no puede superar los 255 caracteres")
    private String description;

    private TaskModel.TaskStatus status;

    @NotNull(message = "El id del usuario es requerido")
    private Long id_user;
}
