/**
 * 请求日志拦截器
 * 
 * 用于记录所有HTTP请求的详细信息，包括请求方法、URL、参数、客户端IP等。
 * 帮助开发者调试和追踪请求。
 */
package com.cupro.drone.interceptor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 请求日志拦截器
 * 
 * @Component 将此类注册为Spring组件
 */
@Component
public class RequestLoggingInterceptor implements HandlerInterceptor {

    /**
     * 日志记录器
     */
    private static final Logger logger = LoggerFactory.getLogger(RequestLoggingInterceptor.class);

    /**
     * 请求处理前执行
     * 
     * 记录请求的详细信息
     * 
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param handler 处理请求的处理器
     * @return true表示继续处理请求，false表示中断请求
     * @throws Exception 异常
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        logger.info("========== 请求开始 ==========");
        logger.info("请求方法: {}", request.getMethod());
        logger.info("请求URL: {}", request.getRequestURL());
        logger.info("请求URI: {}", request.getRequestURI());
        logger.info("查询参数: {}", request.getQueryString());
        logger.info("客户端IP: {}", getClientIp(request));
        logger.info("User-Agent: {}", request.getHeader("User-Agent"));
        logger.info("==============================");
        return true;
    }

    /**
     * 请求处理完成后执行
     * 
     * 记录响应状态码和异常信息
     * 
     * @param request HTTP请求对象
     * @param response HTTP响应对象
     * @param handler 处理请求的处理器
     * @param ex 异常对象（如果有）
     * @throws Exception 异常
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        logger.info("========== 请求结束 ==========");
        logger.info("请求URI: {}", request.getRequestURI());
        logger.info("响应状态码: {}", response.getStatus());
        if (ex != null) {
            logger.error("请求异常: {}", ex.getMessage());
        }
        logger.info("==============================");
    }

    /**
     * 获取客户端真实IP地址
     * 
     * 支持通过代理服务器获取真实IP
     * 
     * @param request HTTP请求对象
     * @return 客户端IP地址
     */
    private String getClientIp(HttpServletRequest request) {
        // 依次检查多个HTTP头，获取真实IP
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        // 如果是多个IP（通过多个代理），取第一个
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }
}