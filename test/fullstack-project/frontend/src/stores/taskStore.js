import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import axios from 'axios'

const API_URL = 'http://localhost:8080/api/tasks'

export const useTaskStore = defineStore('task', () => {
  const tasks = ref([])
  const loading = ref(false)
  const error = ref(null)

  // Computed property to count tasks by status
  const tasksByStatus = computed(() => ({
    TODO: tasks.value.filter(t => t.status === 'TODO').length,
    IN_PROGRESS: tasks.value.filter(t => t.status === 'IN_PROGRESS').length,
    DONE: tasks.value.filter(t => t.status === 'DONE').length
  }))

  // Fetch all tasks
  const fetchTasks = async () => {
    loading.value = true
    error.value = null
    try {
      const response = await axios.get(API_URL)
      tasks.value = response.data
    } catch (err) {
      error.value = err.message || 'Failed to fetch tasks'
      console.error('Error fetching tasks:', err)
    } finally {
      loading.value = false
    }
  }

  // Get a single task by id
  const getTaskById = async (id) => {
    loading.value = true
    error.value = null
    try {
      const response = await axios.get(`${API_URL}/${id}`)
      return response.data
    } catch (err) {
      error.value = err.message || 'Failed to fetch task'
      console.error('Error fetching task:', err)
      return null
    } finally {
      loading.value = false
    }
  }

  // Create a new task
  const createTask = async (taskData) => {
    loading.value = true
    error.value = null
    try {
      const response = await axios.post(API_URL, taskData)
      tasks.value.push(response.data)
      return response.data
    } catch (err) {
      error.value = err.message || 'Failed to create task'
      console.error('Error creating task:', err)
      return null
    } finally {
      loading.value = false
    }
  }

  // Update a task
  const updateTask = async (id, taskData) => {
    loading.value = true
    error.value = null
    try {
      const response = await axios.put(`${API_URL}/${id}`, taskData)
      const index = tasks.value.findIndex(t => t.id === id)
      if (index !== -1) {
        tasks.value[index] = response.data
      }
      return response.data
    } catch (err) {
      error.value = err.message || 'Failed to update task'
      console.error('Error updating task:', err)
      return null
    } finally {
      loading.value = false
    }
  }

  // Delete a task
  const deleteTask = async (id) => {
    loading.value = true
    error.value = null
    try {
      await axios.delete(`${API_URL}/${id}`)
      tasks.value = tasks.value.filter(t => t.id !== id)
      return true
    } catch (err) {
      error.value = err.message || 'Failed to delete task'
      console.error('Error deleting task:', err)
      return false
    } finally {
      loading.value = false
    }
  }

  return {
    // State
    tasks,
    loading,
    error,
    tasksByStatus,

    // Actions
    fetchTasks,
    getTaskById,
    createTask,
    updateTask,
    deleteTask
  }
})
