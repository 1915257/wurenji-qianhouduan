/**
 * 无人机未找到异常
 * 
 * 当根据ID或序列号查询无人机但未找到时抛出此异常。
 */
package com.cupro.drone.exception;

public class DroneNotFoundException extends RuntimeException {
    
    /**
     * 构造函数
     * 
     * @param message 异常消息
     */
    public DroneNotFoundException(String message) {
        super(message);
    }
}