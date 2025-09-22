package com.example.trabalhoFeichas.dtos.response;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Getter;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    private String message;
    private boolean error;
    private T data;

    private ApiResponse(String message, boolean error, T data){
        this.message = message;
        this.error = error;
        this.data = data;
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(message, false, data);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(message, true, null);
    }


}
