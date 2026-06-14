/**
 * 无人机服务接口
 * 
 * 定义无人机业务逻辑的操作方法，包括CRUD操作和AI生成功能。
 * 接口和实现分离，便于测试和扩展。
 */
package com.cupro.drone.service;

import com.cupro.drone.dto.DroneRequest;
import com.cupro.drone.dto.DroneResponse;

import java.util.List;

public interface DroneService {
    
    /**
     * 根据ID查询无人机
     * 
     * @param id 无人机ID
     * @return 无人机响应对象
     * @throws com.cupro.drone.exception.DroneNotFoundException 当无人机不存在时抛出
     */
    DroneResponse getDroneById(Long id);
    
    /**
     * 根据序列号查询无人机
     * 
     * @param serialNumber 序列号
     * @return 无人机响应对象
     * @throws com.cupro.drone.exception.DroneNotFoundException 当无人机不存在时抛出
     */
    DroneResponse getDroneBySerialNumber(String serialNumber);
    
    /**
     * 查询所有无人机
     * 
     * @return 无人机列表
     */
    List<DroneResponse> getAllDrones();
    
    /**
     * 根据型号名称搜索无人机
     * 
     * @param modelName 型号名称（支持模糊查询）
     * @return 匹配的无人机列表
     */
    List<DroneResponse> searchByModelName(String modelName);
    
    /**
     * 创建无人机
     * 
     * @param request 无人机请求对象
     * @return 创建成功的无人机响应对象
     * @throws com.cupro.drone.exception.DroneSerialNumberExistsException 当序列号已存在时抛出
     */
    DroneResponse createDrone(DroneRequest request);
    
    /**
     * 更新无人机
     * 
     * @param id 无人机ID
     * @param request 无人机请求对象
     * @return 更新成功的无人机响应对象
     * @throws com.cupro.drone.exception.DroneNotFoundException 当无人机不存在时抛出
     * @throws com.cupro.drone.exception.DroneSerialNumberExistsException 当序列号已存在时抛出
     */
    DroneResponse updateDrone(Long id, DroneRequest request);
    
    /**
     * 删除无人机
     * 
     * @param id 无人机ID
     * @throws com.cupro.drone.exception.DroneNotFoundException 当无人机不存在时抛出
     */
    void deleteDrone(Long id);
    
    /**
     * 获取无人机总数
     * 
     * @return 无人机数量
     */
    int getTotalCount();
    
    /**
     * AI自动生成无人机
     * 
     * 使用预设的随机数据自动生成无人机属性
     * 
     * @return 生成的无人机响应对象
     */
    DroneResponse generateAiDrone();
}