/**
 * 无人机实体类
 * 
 * 对应数据库中的 drone 表，用于存储无人机的所有信息。
 * 包含无人机的基本属性、性能参数和状态信息。
 */
package com.cupro.drone.entity;

public class Drone {
    /**
     * 主键ID，自增
     */
    private Long id;
    
    /**
     * 型号名称（如：SkyMaster Pro）
     */
    private String modelName;
    
    /**
     * 序列号（唯一标识）
     */
    private String serialNumber;
    
    /**
     * 制造商（如：DJI、Parrot）
     */
    private String manufacturer;
    
    /**
     * 重量（单位：kg）
     */
    private Double weight;
    
    /**
     * 最大飞行时间（单位：分钟）
     */
    private Double maxFlightTime;
    
    /**
     * 最大飞行高度（单位：米）
     */
    private Double maxAltitude;
    
    /**
     * 最大飞行速度（单位：km/h）
     */
    private Double maxSpeed;
    
    /**
     * 相机分辨率（如：4K Ultra HD、1080p Full HD）
     */
    private String cameraResolution;
    
    /**
     * 电池容量（单位：mAh）
     */
    private Integer batteryCapacity;
    
    /**
     * 状态：available(可用)、in_use(使用中)、maintenance(维护中)、decommissioned(已退役)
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
}