/**
 * Vue应用入口文件
 * 负责创建Vue实例并挂载到页面
 */

// 从Vue库中导入createApp函数，用于创建Vue应用实例
import { createApp } from 'vue'

// 导入根组件App.vue，这是应用的核心组件
import App from './App.vue'

// 导入全局样式文件，定义应用的基础样式
import './style.css'

// 导入Bootstrap的JavaScript文件，包含jQuery和Popper.js
// 用于实现Bootstrap的交互功能（如模态框、下拉菜单等）
import 'bootstrap/dist/js/bootstrap.bundle.min.js'

// 创建Vue应用实例，传入根组件App
const app = createApp(App)

// 将Vue应用挂载到页面上的#app元素
// 这会将App组件渲染到index.html中的<div id="app"></div>
app.mount('#app')