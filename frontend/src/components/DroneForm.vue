<template>
  <!-- 无人机表单组件模板 -->
  <div class="card">
    <!-- 卡片头部：根据编辑状态显示不同标题 -->
    <div class="card-header bg-info text-white">
      <h5 class="mb-0">{{ isEditing ? '编辑无人机' : '添加无人机' }}</h5>
    </div>
    <!-- 卡片主体：表单内容 -->
    <div class="card-body">
      <!-- 表单：提交时调用handleSubmit方法 -->
      <form @submit.prevent="handleSubmit">
        <!-- 型号名称（必填） -->
        <div class="form-group">
          <label>型号名称 *</label>
          <input 
            v-model="formData.modelName"
            type="text"
            class="form-control"
            placeholder="请输入型号名称"
            required
          />
        </div>
        
        <!-- 序列号（必填） -->
        <div class="form-group">
          <label>序列号 *</label>
          <input 
            v-model="formData.serialNumber" 
            type="text" 
            class="form-control" 
            placeholder="请输入序列号"
            required
          />
        </div>
        
        <!-- 厂商 -->
        <div class="form-group">
          <label>厂商</label>
          <input 
            v-model="formData.manufacturer" 
            type="text" 
            class="form-control" 
            placeholder="请输入厂商"
          />
        </div>
        
        <!-- 两行布局：重量和最大飞行时间 -->
        <div class="form-row">
          <div class="form-group col-md-6">
            <label>重量 (kg)</label>
            <input 
              v-model.number="formData.weight"
              type="number"
              step="0.1"
              min="0"
              class="form-control"
              placeholder="重量"
            />
          </div>
          <div class="form-group col-md-6">
            <label>最大飞行时间 (min)</label>
            <input 
              v-model.number="formData.maxFlightTime" 
              type="number" 
              min="0"
              class="form-control" 
              placeholder="飞行时间"
            />
          </div>
        </div>
        
        <!-- 两行布局：最大高度和最大速度 -->
        <div class="form-row">
          <div class="form-group col-md-6">
            <label>最大高度 (m)</label>
            <input 
              v-model.number="formData.maxAltitude" 
              type="number" 
              min="0"
              class="form-control" 
              placeholder="最大高度"
            />
          </div>
          <div class="form-group col-md-6">
            <label>最大速度 (km/h)</label>
            <input 
              v-model.number="formData.maxSpeed" 
              type="number" 
              min="0"
              class="form-control" 
              placeholder="最大速度"
            />
          </div>
        </div>
        
        <!-- 两行布局：摄像头分辨率和电池容量 -->
        <div class="form-row">
          <div class="form-group col-md-6">
            <label>摄像头分辨率</label>
            <select v-model="formData.cameraResolution" class="form-control">
              <option value="">请选择</option>
              <option value="4K Ultra HD">4K Ultra HD</option>
              <option value="2.7K HD">2.7K HD</option>
              <option value="1080p Full HD">1080p Full HD</option>
              <option value="720p HD">720p HD</option>
            </select>
          </div>
          <div class="form-group col-md-6">
            <label>电池容量 (mAh)</label>
            <input 
              v-model.number="formData.batteryCapacity" 
              type="number" 
              min="0"
              class="form-control" 
              placeholder="电池容量"
            />
          </div>
        </div>
        
        <!-- 状态选择 -->
        <div class="form-group">
          <label>状态</label>
          <select v-model="formData.status" class="form-control">
            <option value="available">可用</option>
            <option value="in_use">使用中</option>
            <option value="maintenance">维护中</option>
            <option value="decommissioned">已退役</option>
          </select>
        </div>
        
        <!-- 描述文本域 -->
        <div class="form-group">
          <label>描述</label>
          <textarea 
            v-model="formData.description" 
            class="form-control" 
            rows="3"
            placeholder="请输入描述信息"
          ></textarea>
        </div>
        
        <!-- 操作按钮 -->
        <div class="form-group">
          <!-- 提交按钮：根据状态显示不同文本 -->
          <button type="submit" class="btn btn-primary w-100 mb-2">
            {{ isEditing ? '保存修改' : '添加无人机' }}
          </button>
          <!-- AI生成按钮：触发generate事件 -->
          <button 
            type="button" 
            class="btn btn-success w-100"
            @click="$emit('generate')"
          >
            AI自动生成
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script>
/**
 * DroneForm.vue - 无人机表单组件
 * 负责添加和编辑无人机的表单功能
 */

// 导入Vue的响应式API
import { ref, watch } from 'vue'

export default {
  // 组件名称
  name: 'DroneForm',
  
  // 组件属性
  props: {
    // 要编辑的无人机数据（编辑模式时传入）
    drone: {
      type: Object,
      default: null
    },
    // 是否处于编辑模式
    isEditing: {
      type: Boolean,
      default: false
    }
  },
  
  // 组件事件
  emits: ['submit', 'generate', 'cancel'],
  
  // 设置组件逻辑
  setup(props) {
    /**
     * 表单数据对象
     * 包含无人机的所有字段
     */
    const formData = ref({
      modelName: '',           // 型号名称
      serialNumber: '',        // 序列号
      manufacturer: '',        // 厂商
      weight: null,            // 重量 (kg)
      maxFlightTime: null,     // 最大飞行时间 (min)
      maxAltitude: null,       // 最大高度 (m)
      maxSpeed: null,          // 最大速度 (km/h)
      cameraResolution: '',    // 摄像头分辨率
      batteryCapacity: null,   // 电池容量 (mAh)
      status: 'available',     // 状态（默认可用）
      description: ''          // 描述
    })

    /**
     * 监听drone属性变化
     * 当传入新的无人机数据时，更新表单
     */
    watch(() => props.drone, (newDrone) => {
      if (newDrone) {
        formData.value = {
          modelName: newDrone.modelName || '',
          serialNumber: newDrone.serialNumber || '',
          manufacturer: newDrone.manufacturer || '',
          weight: newDrone.weight || null,
          maxFlightTime: newDrone.maxFlightTime || null,
          maxAltitude: newDrone.maxAltitude || null,
          maxSpeed: newDrone.maxSpeed || null,
          cameraResolution: newDrone.cameraResolution || '',
          batteryCapacity: newDrone.batteryCapacity || null,
          status: newDrone.status || 'available',
          description: newDrone.description || ''
        }
      }
    }, { immediate: true })  // immediate: true 表示立即执行一次

    /**
     * 处理表单提交
     * 清理空值后触发submit事件
     */
    const handleSubmit = () => {
      // 深拷贝表单数据
      const data = { ...formData.value }
      // 删除空值字段（null或空字符串）
      Object.keys(data).forEach(key => {
        if (data[key] === null || data[key] === '') {
          delete data[key]
        }
      })
      // 触发submit事件，传递处理后的表单数据
      props.$emit('submit', data)
    }

    // 返回暴露给模板的状态和方法
    return {
      formData,
      handleSubmit
    }
  }
}
</script>