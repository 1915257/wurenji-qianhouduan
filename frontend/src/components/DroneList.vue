<template>
  <!-- 无人机列表组件模板 -->
  <div class="card">
    <!-- 卡片头部：显示标题 -->
    <div class="card-header bg-secondary text-white">
      <h5 class="mb-0">无人机列表</h5>
    </div>
    <!-- 卡片主体：包含表格 -->
    <div class="card-body p-0">
      <!-- 悬停效果表格 -->
      <table class="table table-hover mb-0">
        <!-- 表头 -->
        <thead class="thead-light">
          <tr>
            <th>型号</th>
            <th>序列号</th>
            <th>厂商</th>
            <th>状态</th>
            <th>操作</th>
          </tr>
        </thead>
        <!-- 表体 -->
        <tbody>
          <!-- 遍历无人机列表，渲染每一行 -->
          <tr v-for="drone in drones" :key="drone.id">
            <td>{{ drone.modelName }}</td>       <!-- 型号名称 -->
            <td>{{ drone.serialNumber }}</td>    <!-- 序列号 -->
            <td>{{ drone.manufacturer }}</td>    <!-- 厂商 -->
            <td>
              <!-- 状态标签：根据状态显示不同颜色 -->
              <span 
                class="badge" 
                :class="getStatusClass(drone.status)"
              >
                {{ getStatusText(drone.status) }}
              </span>
            </td>
            <td>
              <!-- 编辑按钮：触发edit事件，传递当前无人机数据 -->
              <button 
                class="btn btn-sm btn-primary mr-2" 
                @click="$emit('edit', drone)"
              >
                编辑
              </button>
              <!-- 删除按钮：触发delete事件，传递无人机ID -->
              <button 
                class="btn btn-sm btn-danger" 
                @click="$emit('delete', drone.id)"
              >
                删除
              </button>
            </td>
          </tr>
          <!-- 空列表提示 -->
          <tr v-if="drones.length === 0">
            <td colspan="5" class="text-center text-muted py-4">
              暂无无人机数据，点击右侧按钮添加或AI生成
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<script>
/**
 * DroneList.vue - 无人机列表组件
 * 负责展示无人机列表，提供编辑和删除操作入口
 */

export default {
  // 组件名称
  name: 'DroneList',
  
  // 组件属性（从父组件接收的数据）
  props: {
    drones: {
      type: Array,      // 类型：数组
      required: true    // 必填
    }
  },
  
  // 组件事件（向父组件发送的事件）
  emits: ['edit', 'delete'],
  
  // 组件方法
  methods: {
    /**
     * 根据状态获取对应的CSS类名
     * @param {string} status - 状态值
     * @returns {string} CSS类名
     */
    getStatusClass(status) {
      const classes = {
        'available': 'badge-success',      // 可用 - 绿色
        'in_use': 'badge-warning',         // 使用中 - 黄色
        'maintenance': 'badge-info',       // 维护中 - 蓝色
        'decommissioned': 'badge-secondary' // 已退役 - 灰色
      }
      return classes[status] || 'badge-secondary'
    },
    
    /**
     * 根据状态获取对应的中文文本
     * @param {string} status - 状态值
     * @returns {string} 中文状态文本
     */
    getStatusText(status) {
      const texts = {
        'available': '可用',
        'in_use': '使用中',
        'maintenance': '维护中',
        'decommissioned': '已退役'
      }
      return texts[status] || status
    }
  }
}
</script>