/**
 * 全局异常处理器
 * 
 * 统一处理应用中的异常，返回统一格式的错误响应。
 */
package com.cupro.drone.exception;

import com.cupro.drone.dto.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理器
 * 
 * @RestControllerAdvice 表示这是一个全局异常处理类
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 日志记录器
     */
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 处理无人机未找到异常
     * 
     * @param ex 异常对象
     * @return 错误响应
     */
    @ExceptionHandler(DroneNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiResponse<Void> handleDroneNotFoundException(DroneNotFoundException ex) {
        logger.warn("Drone not found: {}", ex.getMessage());
        return ApiResponse.error(404, ex.getMessage());
    }

    /**
     * 处理序列号已存在异常
     * 
     * @param ex 异常对象
     * @return 错误响应
     */
    @ExceptionHandler(DroneSerialNumberExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiResponse<Void> handleSerialNumberExistsException(DroneSerialNumberExistsException ex) {
        logger.warn("Serial number exists: {}", ex.getMessage());
        return ApiResponse.error(409, ex.getMessage());
    }

    /**
     * 处理参数校验异常
     * 
     * @param ex 异常对象
     * @return 错误响应，包含具体的字段错误信息
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiResponse<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        // 收集所有字段的校验错误
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        logger.warn("Validation failed: {}", errors);
        return new ApiResponse<>(400, "参数校验失败", errors);
    }

    /**
     * 处理其他未捕获的异常
     * 
     * @param ex 异常对象
     * @return 错误响应
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiResponse<Void> handleGenericException(Exception ex) {
        logger.error("Unexpected error occurred", ex);
        return ApiResponse.error("服务器内部错误");
    }
}