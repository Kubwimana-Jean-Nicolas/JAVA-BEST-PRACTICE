import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/tasks';

export const taskApi = {
  async getAllTasks() {
    const response = await axios.get(API_BASE_URL);
    return response.data;
  },

  async getTaskById(id) {
    const response = await axios.get(`${API_BASE_URL}/${id}`);
    return response.data;
  },

  async createTask(task) {
    const response = await axios.post(API_BASE_URL, task);
    return response.data;
  },

  async updateTask(id, task) {
    const response = await axios.put(`${API_BASE_URL}/${id}`, task);
    return response.data;
  },

  async deleteTask(id) {
    await axios.delete(`${API_BASE_URL}/${id}`);
  }
};