/**
 * 无人机服务实现类
 * 
 * 实现DroneService接口，包含无人机的CRUD操作和AI生成功能。
 * 使用MyBatis进行数据库操作，支持自动生成无人机属性。
 */
package com.cupro.drone.service.impl;

import com.cupro.drone.dto.DroneRequest;
import com.cupro.drone.dto.DroneResponse;
import com.cupro.drone.entity.Drone;
import com.cupro.drone.exception.DroneNotFoundException;
import com.cupro.drone.exception.DroneSerialNumberExistsException;
import com.cupro.drone.repository.DroneMapper;
import com.cupro.drone.service.DroneService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class DroneServiceImpl implements DroneService {

    /**
     * MyBatis Mapper，用于数据库操作
     */
    private final DroneMapper droneMapper;
    
    /**
     * 随机数生成器，用于AI生成无人机属性
     */
    private final Random random = new Random();

    /**
     * 预设的型号名称列表（用于AI生成）
     */
    private static final String[] MODEL_NAMES = {
        "SkyMaster Pro", "Eagle Eye X1", "Cloud Navigator", "Wind Runner",
        "Thunder Hawk", "Nimbus Drone", "Aero Scout", "Falcon View",
        "Pilot Pro", "Drone Xtreme", "Air Sentinel", "Hover Max"
    };

    /**
     * 预设的制造商列表（用于AI生成）
     */
    private static final String[] MANUFACTURERS = {
        "DJI", "Parrot", "Autel Robotics", "Yuneec",
        "Skydio", "Hubsan", "Syma", "PowerVision"
    };

    /**
     * 预设的相机分辨率列表（用于AI生成）
     */
    private static final String[] RESOLUTIONS = {
        "4K Ultra HD", "2.7K HD", "1080p Full HD", "720p HD"
    };

    /**
     * 预设的状态列表（用于AI生成）
     */
    private static final String[] STATUSES = {"available", "in_use", "maintenance", "decommissioned"};

    /**
     * 构造函数，注入DroneMapper
     * 
     * @param droneMapper MyBatis Mapper对象
     */
    public DroneServiceImpl(DroneMapper droneMapper) {
        this.droneMapper = droneMapper;
    }

    @Override
    public DroneResponse getDroneById(Long id) {
        // 根据ID查询无人机
        Drone drone = droneMapper.findById(id);
        if (drone == null) {
            throw new DroneNotFoundException("无人机不存在，ID: " + id);
        }
        return DroneResponse.fromEntity(drone);
    }

    @Override
    public DroneResponse getDroneBySerialNumber(String serialNumber) {
        // 根据序列号查询无人机
        Drone drone = droneMapper.findBySerialNumber(serialNumber);
        if (drone == null) {
            throw new DroneNotFoundException("无人机不存在，序列号: " + serialNumber);
        }
        return DroneResponse.fromEntity(drone);
    }

    @Override
    public List<DroneResponse> getAllDrones() {
        // 查询所有无人机，按创建时间降序排列
        List<Drone> drones = droneMapper.findAll();
        return drones.stream()
                .map(DroneResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    public List<DroneResponse> searchByModelName(String modelName) {
        // 根据型号名称模糊搜索无人机
        List<Drone> drones = droneMapper.findByModelName(modelName);
        return drones.stream()
                .map(DroneResponse::fromEntity)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional  // 添加事务注解，确保数据一致性
    public DroneResponse createDrone(DroneRequest request) {
        // 检查序列号是否已存在
        Drone existing = droneMapper.findBySerialNumber(request.getSerialNumber());
        if (existing != null) {
            throw new DroneSerialNumberExistsException("序列号已存在: " + request.getSerialNumber());
        }

        // 创建无人机实体对象
        Drone drone = new Drone();
        drone.setModelName(request.getModelName());
        drone.setSerialNumber(request.getSerialNumber());
        
        // 如果请求中没有提供某些属性，则使用AI自动生成
        drone.setManufacturer(request.getManufacturer() != null ? request.getManufacturer() : MANUFACTURERS[random.nextInt(MANUFACTURERS.length)]);
        drone.setWeight(request.getWeight() != null ? request.getWeight() : Math.round(random.nextDouble() * 5 + 0.5) * 0.1);
        drone.setMaxFlightTime(request.getMaxFlightTime() != null ? request.getMaxFlightTime() : (double) Math.round(random.nextDouble() * 30 + 15));
        drone.setMaxAltitude(request.getMaxAltitude() != null ? request.getMaxAltitude() : (double) Math.round(random.nextDouble() * 3000 + 500));
        drone.setMaxSpeed(request.getMaxSpeed() != null ? request.getMaxSpeed() : (double) Math.round(random.nextDouble() * 80 + 50));
        drone.setCameraResolution(request.getCameraResolution() != null ? request.getCameraResolution() : RESOLUTIONS[random.nextInt(RESOLUTIONS.length)]);
        drone.setBatteryCapacity(request.getBatteryCapacity() != null ? request.getBatteryCapacity() : (random.nextInt(10) + 1) * 1000);
        drone.setStatus(request.getStatus() != null ? request.getStatus() : STATUSES[random.nextInt(STATUSES.length)]);
        drone.setDescription(request.getDescription() != null ? request.getDescription() : generateDescription(drone));
        
        // 设置创建时间和更新时间
        drone.setCreatedAt(java.time.LocalDateTime.now().toString());
        drone.setUpdatedAt(java.time.LocalDateTime.now().toString());

        // 插入数据库
        droneMapper.insert(drone);
        return DroneResponse.fromEntity(drone);
    }

    @Override
    @Transactional  // 添加事务注解，确保数据一致性
    public DroneResponse updateDrone(Long id, DroneRequest request) {
        // 检查无人机是否存在
        Drone existing = droneMapper.findById(id);
        if (existing == null) {
            throw new DroneNotFoundException("无人机不存在，ID: " + id);
        }

        // 检查序列号是否被其他无人机使用
        Drone bySerial = droneMapper.findBySerialNumber(request.getSerialNumber());
        if (bySerial != null && !bySerial.getId().equals(id)) {
            throw new DroneSerialNumberExistsException("序列号已存在: " + request.getSerialNumber());
        }

        // 更新无人机属性
        existing.setModelName(request.getModelName());
        existing.setSerialNumber(request.getSerialNumber());
        existing.setManufacturer(request.getManufacturer());
        existing.setWeight(request.getWeight());
        existing.setMaxFlightTime(request.getMaxFlightTime());
        existing.setMaxAltitude(request.getMaxAltitude());
        existing.setMaxSpeed(request.getMaxSpeed());
        existing.setCameraResolution(request.getCameraResolution());
        existing.setBatteryCapacity(request.getBatteryCapacity());
        existing.setStatus(request.getStatus());
        existing.setDescription(request.getDescription());
        existing.setUpdatedAt(java.time.LocalDateTime.now().toString());

        // 更新数据库
        droneMapper.update(existing);
        return DroneResponse.fromEntity(existing);
    }

    @Override
    @Transactional  // 添加事务注解，确保数据一致性
    public void deleteDrone(Long id) {
        // 检查无人机是否存在
        Drone drone = droneMapper.findById(id);
        if (drone == null) {
            throw new DroneNotFoundException("无人机不存在，ID: " + id);
        }
        // 删除无人机
        droneMapper.deleteById(id);
    }

    @Override
    public int getTotalCount() {
        // 获取无人机总数
        return droneMapper.count();
    }

    @Override
    @Transactional  // 添加事务注解，确保数据一致性
    public DroneResponse generateAiDrone() {
        // AI自动生成无人机
        Drone drone = new Drone();
        drone.setModelName(MODEL_NAMES[random.nextInt(MODEL_NAMES.length)]);
        drone.setSerialNumber(generateSerialNumber());
        drone.setManufacturer(MANUFACTURERS[random.nextInt(MANUFACTURERS.length)]);
        drone.setWeight(Math.round(random.nextDouble() * 5 + 0.5) * 0.1);
        drone.setMaxFlightTime((double) Math.round(random.nextDouble() * 30 + 15));
        drone.setMaxAltitude((double) Math.round(random.nextDouble() * 3000 + 500));
        drone.setMaxSpeed((double) Math.round(random.nextDouble() * 80 + 50));
        drone.setCameraResolution(RESOLUTIONS[random.nextInt(RESOLUTIONS.length)]);
        drone.setBatteryCapacity((random.nextInt(10) + 1) * 1000);
        drone.setStatus(STATUSES[random.nextInt(STATUSES.length)]);
        drone.setDescription(generateDescription(drone));
        drone.setCreatedAt(java.time.LocalDateTime.now().toString());
        drone.setUpdatedAt(java.time.LocalDateTime.now().toString());

        // 插入数据库
        droneMapper.insert(drone);
        return DroneResponse.fromEntity(drone);
    }

    /**
     * 生成随机序列号
     * 
     * @return 生成的序列号（格式：DR-XXXXXXXXX）
     */
    private String generateSerialNumber() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        sb.append("DR-");
        for (int i = 0; i < 8; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    /**
     * 根据无人机属性生成描述信息
     * 
     * @param drone 无人机实体对象
     * @return 生成的描述信息
     */
    private String generateDescription(Drone drone) {
        List<String> features = new ArrayList<>();
        
        // 根据重量判断特性
        if (drone.getWeight() < 1.0) {
            features.add("超轻便携设计");
        } else if (drone.getWeight() > 3.0) {
            features.add("专业级负载能力");
        }
        
        // 根据飞行时间判断特性
        if (drone.getMaxFlightTime() > 30) {
            features.add("超长续航");
        }
        
        // 根据相机分辨率判断特性
        if (drone.getCameraResolution().equals("4K Ultra HD")) {
            features.add("高清影像采集");
        }
        
        // 根据最大高度判断特性
        if (drone.getMaxAltitude() > 2000) {
            features.add("高空作业能力");
        }
        
        // 如果没有匹配的特性，使用默认描述
        if (features.isEmpty()) {
            features.add("高性能无人机");
        }
        
        return String.join("，", features) + "。由AI自动生成。";
    }
}