package org.example.dto;

import java.time.Instant;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {

    @Getter
    private boolean success;

    @Getter
    private String message;

    @Getter
    private int status;

    @Getter 
    private T data;

    @Getter
    private Instant timestamp;

    @Getter
    Map<String,String> errors;

    public ApiResponse(){
        this.timestamp = Instant.now();
    }


    public static <T> ApiResponse<T> success(T data,String message,int status){
        ApiResponse<T> res = new ApiResponse<>();
        res.success = true;
        res.status = status;
        res.data = data;
        res.message = message;
        return res;
    }

    public static <T> ApiResponse<T> success(T data,String message){
        ApiResponse<T> res = new ApiResponse<>();
        res.success = true;
        res.status = 200;
        res.data = data;
        res.message = message;
        return res;
    }


    public static <T> ApiResponse<T> badRequest(String message,Map<String,String> errors){
        ApiResponse<T> res = new ApiResponse<>();
        res.success = false;
        res.status = 400;
        res.errors = errors;
        res.message = message;
        return res;
    }
     public static <T> ApiResponse<T> badRequest(String message){
        ApiResponse<T> res = new ApiResponse<>();
        res.success = false;
        res.status = 400;
        res.message = message;
        return res;
    }

    public static <T> ApiResponse<T> error(String message,Map<String,String> errors,int status){
        ApiResponse<T> res = new ApiResponse<>();
        res.success = false;
        res.status = status;
        res.errors = errors;
        res.message = message;
        return res;
    }

    public static <T> ApiResponse<T> error(String message,int status){
        ApiResponse<T> res = new ApiResponse<>();
        res.success = false;
        res.status = status;
        res.message = message;
        return res;
    }
    
}
