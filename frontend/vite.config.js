/**
 * Vite 构建工具配置文件
 * 用于配置Vue项目的开发服务器和构建选项
 */

// 导入Vite的配置函数
import { defineConfig } from 'vite'
// 导入Vue插件，使Vite能够处理.vue文件
import vue from '@vitejs/plugin-vue'

// 导出配置对象
export default defineConfig({
  // 配置使用的插件，这里使用Vue插件
  plugins: [vue()],
  
  // 开发服务器配置
  server: {
    // 设置开发服务器端口为5173
    port: 5173,
    
    // 配置代理，解决前端跨域问题
    proxy: {
      // 将所有/api开头的请求代理到后端服务器
      '/api': {
        // 后端服务器地址
        target: 'http://localhost:8080',
        // 开启跨域请求头修改
        changeOrigin: true
      }
    }
  }
})