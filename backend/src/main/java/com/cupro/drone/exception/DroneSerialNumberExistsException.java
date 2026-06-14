/**
 * 序列号已存在异常
 * 
 * 当创建或更新无人机时，序列号已被其他无人机使用时抛出此异常。
 */
package com.cupro.drone.exception;

public class DroneSerialNumberExistsException extends RuntimeException {
    
    /**
     * 构造函数
     * 
     * @param message 异常消息
     */
    public DroneSerialNumberExistsException(String message) {
        super(message);
    }
}