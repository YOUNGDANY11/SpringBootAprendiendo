package com.example.demo.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse <T>{
    private String status;
    private String mensaje;
    private T data;

    //Respuesta exitosa con data
    public static <T> ApiResponse <T> success(String mensaje, T data){
        return new ApiResponse<>("Success",mensaje,data);
    }

    //Respuesta exitosa SIN data (ej:eliminar)
    public static <T> ApiResponse <T> success(String mensaje){
        return new ApiResponse<>("Success",mensaje, null);
    }

    //Respuesta de error
    public static  <T> ApiResponse <T> error(String mensaje){
        return new ApiResponse<>("Error",mensaje,null);
    }
}
