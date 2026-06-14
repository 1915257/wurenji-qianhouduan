/**
 * 无人机数据访问接口（Mapper）
 * 
 * 使用MyBatis进行数据库操作，定义无人机的CRUD方法。
 */
package com.cupro.drone.repository;

import com.cupro.drone.entity.Drone;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 无人机Mapper接口
 * 
 * @Mapper 标记为MyBatis Mapper接口
 */
@Mapper
public interface DroneMapper {
    
    /**
     * 查询所有无人机
     * 
     * @return 无人机列表
     */
    List<Drone> findAll();
    
    /**
     * 根据ID查询无人机
     * 
     * @param id 无人机ID
     * @return 无人机对象（如果不存在返回null）
     */
    Drone findById(Long id);
    
    /**
     * 根据序列号查询无人机
     * 
     * @param serialNumber 序列号
     * @return 无人机对象（如果不存在返回null）
     */
    Drone findBySerialNumber(String serialNumber);
    
    /**
     * 根据型号名称模糊查询无人机
     * 
     * @param modelName 型号名称
     * @return 匹配的无人机列表
     */
    List<Drone> findByModelName(String modelName);
    
    /**
     * 插入无人机记录
     * 
     * @param drone 无人机对象
     * @return 受影响的行数
     */
    int insert(Drone drone);
    
    /**
     * 更新无人机记录
     * 
     * @param drone 无人机对象（必须包含ID）
     * @return 受影响的行数
     */
    int update(Drone drone);
    
    /**
     * 根据ID删除无人机
     * 
     * @param id 无人机ID
     * @return 受影响的行数
     */
    int deleteById(Long id);
    
    /**
     * 获取无人机总数
     * 
     * @return 无人机数量
     */
    int count();
}