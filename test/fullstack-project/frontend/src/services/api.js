import axios from 'axios'

const API_BASE_URL = 'http://localhost:8080/api'

const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json'
  }
})

// Add request interceptor for logging
apiClient.interceptors.request.use(
  config => {
    console.log('API Request:', config.method.toUpperCase(), config.url)
    return config
  },
  error => Promise.reject(error)
)

// Add response interceptor for error handling
apiClient.interceptors.response.use(
  response => {
    console.log('API Response:', response.status)
    return response
  },
  error => {
    console.error('API Error:', error.message)
    return Promise.reject(error)
  }
)

export const taskApi = {
  // Get all tasks
  getAllTasks: () => apiClient.get('/tasks'),

  // Get a single task
  getTask: (id) => apiClient.get(`/tasks/${id}`),

  // Create a new task
  createTask: (taskData) => apiClient.post('/tasks', taskData),

  // Update a task
  updateTask: (id, taskData) => apiClient.put(`/tasks/${id}`, taskData),

  // Delete a task
  deleteTask: (id) => apiClient.delete(`/tasks/${id}`)
}

export default apiClient
