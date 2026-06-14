/**
 * 无人机控制器
 * 
 * 处理无人机相关的HTTP请求，提供RESTful API接口。
 * 包括CRUD操作和AI生成功能。
 */
package com.cupro.drone.controller;

import com.cupro.drone.dto.ApiResponse;
import com.cupro.drone.dto.DroneRequest;
import com.cupro.drone.dto.DroneResponse;
import com.cupro.drone.service.DroneService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import java.util.List;

/**
 * 无人机管理API控制器
 * 
 * @RestController 表示这是一个REST控制器
 * @RequestMapping("/api/drones") 定义基础URL路径
 * @Validated 启用参数校验
 */
@RestController
@RequestMapping("/api/drones")
@Validated
public class DroneController {

    /**
     * 日志记录器
     */
    private static final Logger logger = LoggerFactory.getLogger(DroneController.class);

    /**
     * 无人机服务，通过构造函数注入
     */
    private final DroneService droneService;

    /**
     * 构造函数，注入DroneService
     * 
     * @param droneService 无人机服务对象
     */
    public DroneController(DroneService droneService) {
        this.droneService = droneService;
    }

    /**
     * 查询所有无人机
     * 
     * @return 无人机列表
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<DroneResponse>>> getAllDrones() {
        logger.info("查询所有无人机");
        List<DroneResponse> drones = droneService.getAllDrones();
        return ResponseEntity.ok(ApiResponse.success(drones));
    }

    /**
     * 根据ID查询无人机
     * 
     * @param id 无人机ID（必须大于0）
     * @return 无人机详情
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DroneResponse>> getDroneById(
            @PathVariable @Min(value = 1, message = "ID必须大于0") Long id) {
        logger.info("根据ID查询无人机: {}", id);
        DroneResponse drone = droneService.getDroneById(id);
        return ResponseEntity.ok(ApiResponse.success(drone));
    }

    /**
     * 根据型号名称搜索无人机
     * 
     * @param modelName 型号名称（支持模糊查询）
     * @return 匹配的无人机列表
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<DroneResponse>>> searchByModelName(
            @RequestParam String modelName) {
        logger.info("根据型号名称搜索无人机: {}", modelName);
        List<DroneResponse> drones = droneService.searchByModelName(modelName);
        return ResponseEntity.ok(ApiResponse.success(drones));
    }

    /**
     * 创建无人机
     * 
     * @param request 无人机创建请求
     * @return 创建成功的无人机
     */
    @PostMapping
    public ResponseEntity<ApiResponse<DroneResponse>> createDrone(
            @Valid @RequestBody DroneRequest request) {
        logger.info("创建无人机: {}", request.getModelName());
        DroneResponse drone = droneService.createDrone(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("创建成功", drone));
    }

    /**
     * 更新无人机
     * 
     * @param id 无人机ID（必须大于0）
     * @param request 无人机更新请求
     * @return 更新成功的无人机
     */
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DroneResponse>> updateDrone(
            @PathVariable @Min(value = 1, message = "ID必须大于0") Long id,
            @Valid @RequestBody DroneRequest request) {
        logger.info("更新无人机，ID: {}", id);
        DroneResponse drone = droneService.updateDrone(id, request);
        return ResponseEntity.ok(ApiResponse.success("更新成功", drone));
    }

    /**
     * 删除无人机
     * 
     * @param id 无人机ID（必须大于0）
     * @return 删除结果
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteDrone(
            @PathVariable @Min(value = 1, message = "ID必须大于0") Long id) {
        logger.info("删除无人机，ID: {}", id);
        droneService.deleteDrone(id);
        return ResponseEntity.ok(ApiResponse.success("删除成功", null));
    }

    /**
     * AI生成无人机
     * 
     * 使用AI自动生成随机属性的无人机
     * 
     * @return 生成的无人机
     */
    @PostMapping("/generate")
    public ResponseEntity<ApiResponse<DroneResponse>> generateAiDrone() {
        logger.info("AI生成无人机");
        DroneResponse drone = droneService.generateAiDrone();
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("AI生成成功", drone));
    }

    /**
     * 获取无人机总数
     * 
     * @return 无人机数量
     */
    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Integer>> getTotalCount() {
        logger.info("获取无人机总数");
        int count = droneService.getTotalCount();
        return ResponseEntity.ok(ApiResponse.success(count));
    }
}