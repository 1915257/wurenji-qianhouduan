/**
 * 无人机响应DTO（数据传输对象）
 * 
 * 用于封装返回给前端的无人机数据。
 * 提供从实体类转换为响应DTO的静态方法。
 */
package com.cupro.drone.dto;

import com.cupro.drone.entity.Drone;

public class DroneResponse {
    
    /**
     * 主键ID
     */
    private Long id;
    
    /**
     * 型号名称
     */
    private String modelName;
    
    /**
     * 序列号
     */
    private String serialNumber;
    
    /**
     * 制造商
     */
    private String manufacturer;
    
    /**
     * 重量（kg）
     */
    private Double weight;
    
    /**
     * 最大飞行时间（分钟）
     */
    private Double maxFlightTime;
    
    /**
     * 最大高度（米）
     */
    private Double maxAltitude;
    
    /**
     * 最大速度（km/h）
     */
    private Double maxSpeed;
    
    /**
     * 相机分辨率
     */
    private String cameraResolution;
    
    /**
     * 电池容量（mAh）
     */
    private Integer batteryCapacity;
    
    /**
     * 状态
     */
    private String status;
    
    /**
     * 描述信息
     */
    private String description;
    
    /**
     * 创建时间
     */
    private String createdAt;
    
    /**
     * 更新时间
     */
    private String updatedAt;

    // ============ Getter 和 Setter 方法 ============
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public Double getMaxFlightTime() {
        return maxFlightTime;
    }

    public void setMaxFlightTime(Double maxFlightTime) {
        this.maxFlightTime = maxFlightTime;
    }

    public Double getMaxAltitude() {
        return maxAltitude;
    }

    public void setMaxAltitude(Double maxAltitude) {
        this.maxAltitude = maxAltitude;
    }

    public Double getMaxSpeed() {
        return maxSpeed;
    }

    public void setMaxSpeed(Double maxSpeed) {
        this.maxSpeed = maxSpeed;
    }

    public String getCameraResolution() {
        return cameraResolution;
    }

    public void setCameraResolution(String cameraResolution) {
        this.cameraResolution = cameraResolution;
    }

    public Integer getBatteryCapacity() {
        return batteryCapacity;
    }

    public void setBatteryCapacity(Integer batteryCapacity) {
        this.batteryCapacity = batteryCapacity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    /**
     * 从实体类转换为响应DTO
     * 
     * @param drone 无人机实体对象
     * @return DroneResponse响应对象
     */
    public static DroneResponse fromEntity(Drone drone) {
        DroneResponse response = new DroneResponse();
        response.setId(drone.getId());
        response.setModelName(drone.getModelName());
        response.setSerialNumber(drone.getSerialNumber());
        response.setManufacturer(drone.getManufacturer());
        response.setWeight(drone.getWeight());
        response.setMaxFlightTime(drone.getMaxFlightTime());
        response.setMaxAltitude(drone.getMaxAltitude());
        response.setMaxSpeed(drone.getMaxSpeed());
        response.setCameraResolution(drone.getCameraResolution());
        response.setBatteryCapacity(drone.getBatteryCapacity());
        response.setStatus(drone.getStatus());
        response.setDescription(drone.getDescription());
        response.setCreatedAt(drone.getCreatedAt());
        response.setUpdatedAt(drone.getUpdatedAt());
        return response;
    }
}