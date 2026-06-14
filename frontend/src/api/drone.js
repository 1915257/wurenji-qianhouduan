/**
 * 无人机API接口封装
 * 封装与后端无人机管理相关的所有API请求
 * 使用axios库进行HTTP请求
 */

// 导入axios库，用于发送HTTP请求
import axios from 'axios'

// 定义API基础路径，所有无人机相关API都以/api/drones开头
const BASE_URL = '/api/drones'

/**
 * 获取所有无人机列表
 * @returns {Promise} 返回包含无人机列表的响应数据
 */
export const getDrones = async () => {
  const response = await axios.get(BASE_URL)
  return response.data
}

/**
 * 根据ID获取单个无人机信息
 * @param {number} id - 无人机ID
 * @returns {Promise} 返回单个无人机的响应数据
 */
export const getDroneById = async (id) => {
  const response = await axios.get(`${BASE_URL}/${id}`)
  return response.data
}

/**
 * 根据型号名称搜索无人机
 * @param {string} modelName - 型号名称关键词
 * @returns {Promise} 返回搜索结果的响应数据
 */
export const searchDrones = async (modelName) => {
  const response = await axios.get(`${BASE_URL}/search?modelName=${encodeURIComponent(modelName)}`)
  return response.data
}

/**
 * 创建新无人机
 * @param {object} data - 无人机数据对象
 * @returns {Promise} 返回创建结果的响应数据
 */
export const createDrone = async (data) => {
  const response = await axios.post(BASE_URL, data)
  return response.data
}

/**
 * 更新无人机信息
 * @param {number} id - 要更新的无人机ID
 * @param {object} data - 更新的无人机数据
 * @returns {Promise} 返回更新结果的响应数据
 */
export const updateDrone = async (id, data) => {
  const response = await axios.put(`${BASE_URL}/${id}`, data)
  return response.data
}

/**
 * 删除无人机
 * @param {number} id - 要删除的无人机ID
 * @returns {Promise} 返回删除结果的响应数据
 */
export const deleteDrone = async (id) => {
  const response = await axios.delete(`${BASE_URL}/${id}`)
  return response.data
}

/**
 * AI自动生成无人机
 * @returns {Promise} 返回生成结果的响应数据
 */
export const generateDrone = async () => {
  const response = await axios.post(`${BASE_URL}/generate`)
  return response.data
}

/**
 * 获取无人机总数
 * @returns {Promise} 返回无人机数量的响应数据
 */
export const getCount = async () => {
  const response = await axios.get(`${BASE_URL}/count`)
  return response.data
}