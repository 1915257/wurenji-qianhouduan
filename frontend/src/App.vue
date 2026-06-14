<template>
  <!-- 应用根组件模板 -->
  <div class="container-fluid">
    <!-- 页面头部：显示系统标题 -->
    <header class="bg-primary text-white py-4 mb-4">
      <div class="container">
        <h1 class="h2">无人机信息管理系统</h1>
        <p class="text-light">无人机信息的录入、查询、删除和修改</p>
      </div>
    </header>

    <!-- 主内容区域：分为左右两栏 -->
    <div class="container">
      <div class="row">
        <!-- 左侧：无人机列表组件 -->
        <div class="col-md-8">
          <DroneList 
            :drones="drones"
            @edit="openEditModal"
            @delete="handleDelete"
          />
        </div>
        <!-- 右侧：无人机表单组件（用于添加） -->
        <div class="col-md-4">
          <DroneForm 
            :drone="editingDrone"
            :isEditing="isEditing"
            @submit="handleSubmit"
            @generate="handleGenerate"
            @cancel="cancelEdit"
          />
        </div>
      </div>
    </div>

    <!-- 编辑/添加无人机的模态框 -->
    <div class="modal fade" id="editModal" tabindex="-1" role="dialog">
      <div class="modal-dialog modal-lg" role="document">
        <div class="modal-content">
          <div class="modal-header">
            <h5 class="modal-title">{{ isEditing ? '编辑无人机' : '添加无人机' }}</h5>
            <button type="button" class="close" data-dismiss="modal" @click="cancelEdit">
              <span>&times;</span>
            </button>
          </div>
          <div class="modal-body">
            <!-- 在模态框中嵌入表单组件 -->
            <DroneForm 
              :drone="editingDrone"
              :isEditing="isEditing"
              @submit="handleModalSubmit"
              @cancel="cancelEdit"
            />
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
/**
 * App.vue - 应用根组件
 * 负责整合所有子组件，管理全局状态和业务逻辑
 */

// 导入Vue的响应式API和生命周期钩子
import { ref, onMounted } from 'vue'

// 导入子组件
import DroneList from './components/DroneList.vue'
import DroneForm from './components/DroneForm.vue'

// 导入API接口函数
import { getDrones, createDrone, updateDrone, deleteDrone, generateDrone } from './api/drone'

export default {
  // 组件名称
  name: 'App',
  
  // 注册子组件
  components: {
    DroneList,
    DroneForm
  },
  
  // 设置组件逻辑（使用Vue 3 Composition API）
  setup() {
    // 响应式状态：无人机列表
    const drones = ref([])
    // 响应式状态：正在编辑的无人机数据
    const editingDrone = ref(null)
    // 响应式状态：是否处于编辑模式
    const isEditing = ref(false)

    /**
     * 加载无人机列表
     * 从后端API获取所有无人机数据
     */
    const loadDrones = async () => {
      try {
        const response = await getDrones()
        if (response.code === 200) {
          drones.value = response.data
        }
      } catch (error) {
        console.error('加载无人机列表失败:', error)
      }
    }

    /**
     * 打开编辑模态框
     * @param {object} drone - 要编辑的无人机对象
     */
    const openEditModal = (drone) => {
      // 深拷贝无人机数据，避免直接修改原数据
      editingDrone.value = { ...drone }
      isEditing.value = true
      // 使用jQuery调用Bootstrap模态框
      $('#editModal').modal('show')
    }

    /**
     * 取消编辑
     * 重置编辑状态并关闭模态框
     */
    const cancelEdit = () => {
      editingDrone.value = null
      isEditing.value = false
      $('#editModal').modal('hide')
    }

    /**
     * 处理表单提交（右侧表单添加）
     * @param {object} data - 表单数据
     */
    const handleSubmit = async (data) => {
      try {
        const response = await createDrone(data)
        if (response.code === 200) {
          // 重新加载列表
          await loadDrones()
          alert('创建成功')
        }
      } catch (error) {
        console.error('创建无人机失败:', error)
        alert('创建失败')
      }
    }

    /**
     * 处理模态框中的表单提交（编辑或添加）
     * @param {object} data - 表单数据
     */
    const handleModalSubmit = async (data) => {
      try {
        let response
        if (isEditing.value) {
          // 编辑模式：调用更新API
          response = await updateDrone(editingDrone.value.id, data)
        } else {
          // 添加模式：调用创建API
          response = await createDrone(data)
        }
        if (response.code === 200) {
          // 重新加载列表
          await loadDrones()
          // 关闭模态框
          cancelEdit()
          alert(isEditing.value ? '更新成功' : '创建成功')
        }
      } catch (error) {
        console.error('操作失败:', error)
        alert('操作失败')
      }
    }

    /**
     * 处理删除操作
     * @param {number} id - 要删除的无人机ID
     */
    const handleDelete = async (id) => {
      // 确认删除
      if (!confirm('确定要删除该无人机吗？')) {
        return
      }
      try {
        const response = await deleteDrone(id)
        if (response.code === 200) {
          // 重新加载列表
          await loadDrones()
          alert('删除成功')
        }
      } catch (error) {
        console.error('删除失败:', error)
        alert('删除失败')
      }
    }

    /**
     * 处理AI生成无人机
     */
    const handleGenerate = async () => {
      try {
        const response = await generateDrone()
        if (response.code === 200) {
          // 重新加载列表
          await loadDrones()
          alert('AI生成成功')
        }
      } catch (error) {
        console.error('AI生成失败:', error)
        alert('AI生成失败')
      }
    }

    /**
     * 组件挂载时执行
     * 初始化加载无人机列表
     */
    onMounted(() => {
      loadDrones()
    })

    // 返回暴露给模板的状态和方法
    return {
      drones,
      editingDrone,
      isEditing,
      openEditModal,
      cancelEdit,
      handleSubmit,
      handleModalSubmit,
      handleDelete,
      handleGenerate
    }
  }
}
</script>