/**
 * 无人机请求DTO（数据传输对象）
 * 
 * 用于接收前端发送的无人机创建或更新请求数据。
 * 使用Hibernate Validation注解进行参数校验。
 */
package com.cupro.drone.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Positive;

public class DroneRequest {
    
    /**
     * 型号名称（必填）
     */
    @NotBlank(message = "型号名称不能为空")
    private String modelName;
    
    /**
     * 序列号（必填，唯一）
     */
    @NotBlank(message = "序列号不能为空")
    private String serialNumber;
    
    /**
     * 制造商（选填）
     */
    private String manufacturer;
    
    /**
     * 重量（必须为正数）
     */
    @Positive(message = "重量必须为正数")
    private Double weight;
    
    /**
     * 最大飞行时间（必须为正数）
     */
    @Positive(message = "最大飞行时间必须为正数")
    private Double maxFlightTime;
    
    /**
     * 最大高度（必须为正数）
     */
    @Positive(message = "最大高度必须为正数")
    private Double maxAltitude;
    
    /**
     * 最大速度（必须为正数）
     */
    @Positive(message = "最大速度必须为正数")
    private Double maxSpeed;
    
    /**
     * 相机分辨率（选填）
     */
    private String cameraResolution;
    
    /**
     * 电池容量（必须为正数）
     */
    @Positive(message = "电池容量必须为正数")
    private Integer batteryCapacity;
    
    /**
     * 状态（选填，默认available）
     */
    private String status;
    
    /**
     * 描述信息（选填）
     */
    private String description;

    // ============ Getter 和 Setter 方法 ============
    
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
}