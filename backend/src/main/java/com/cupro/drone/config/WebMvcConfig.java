/**
 * Web MVC配置类
 * 
 * 配置拦截器和跨域访问设置。
 */
package com.cupro.drone.config;

import com.cupro.drone.interceptor.RequestLoggingInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC配置类
 * 
 * 实现WebMvcConfigurer接口，自定义Spring MVC配置。
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 请求日志拦截器
     */
    private final RequestLoggingInterceptor requestLoggingInterceptor;

    /**
     * 构造函数，注入请求日志拦截器
     * 
     * @param requestLoggingInterceptor 请求日志拦截器
     */
    public WebMvcConfig(RequestLoggingInterceptor requestLoggingInterceptor) {
        this.requestLoggingInterceptor = requestLoggingInterceptor;
    }

    /**
     * 注册拦截器
     * 
     * 将请求日志拦截器注册到Spring MVC中，拦截所有请求。
     * 
     * @param registry 拦截器注册表
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(requestLoggingInterceptor).addPathPatterns("/**");
    }

    /**
     * 配置跨域访问（CORS）
     * 
     * 允许前端跨域访问API接口。
     * 
     * @param registry CORS注册表
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("*")  // 允许所有来源
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")  // 允许的HTTP方法
                .allowedHeaders("*")  // 允许所有请求头
                .maxAge(3600);  // 预检请求缓存时间
    }
}