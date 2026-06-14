/**
 * 无人机信息管理系统 - Spring Boot 应用入口类
 * 
 * 这是整个应用程序的启动点，负责初始化Spring Boot应用上下文。
 * 使用 @MapperScan 注解扫描MyBatis的Mapper接口所在的包。
 */
package com.cupro.drone;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot 应用主类
 * 
 * @SpringBootApplication 是一个组合注解，包含以下三个注解：
 * - @Configuration: 标记该类为配置类
 * - @EnableAutoConfiguration: 启用自动配置
 * - @ComponentScan: 扫描组件（控制器、服务、配置等）
 */
@SpringBootApplication
@MapperScan("com.cupro.drone.repository")  // 扫描MyBatis Mapper接口
public class DroneApplication {

    /**
     * 应用程序入口方法
     * 
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(DroneApplication.class, args);
    }
}