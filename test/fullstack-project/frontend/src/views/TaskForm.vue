<template>
  <div class="task-form-container">
    <div class="form-header">
      <router-link to="/" class="back-link">← Back to Tasks</router-link>
      <h1>{{ isEditMode ? 'Edit Task' : 'Create New Task' }}</h1>
    </div>

    <div v-if="loading" class="loading">
      <p>{{ isEditMode ? 'Loading task...' : 'Creating...' }}</p>
    </div>

    <div v-else-if="error" class="error">
      <p>Error: {{ error }}</p>
    </div>

    <form @submit.prevent="submitForm" class="task-form">
      <div class="form-group">
        <label for="title">Task Title *</label>
        <input
          id="title"
          v-model="formData.title"
          type="text"
          placeholder="Enter task title"
          required
          class="form-control"
        />
        <span v-if="errors.title" class="error-message">{{ errors.title }}</span>
      </div>

      <div class="form-group">
        <label for="description">Description</label>
        <textarea
          id="description"
          v-model="formData.description"
          placeholder="Enter task description (optional)"
          class="form-control"
          rows="5"
        ></textarea>
      </div>

      <div class="form-group">
        <label for="status">Status</label>
        <select v-model="formData.status" id="status" class="form-control">
          <option value="TODO">To Do</option>
          <option value="IN_PROGRESS">In Progress</option>
          <option value="DONE">Done</option>
        </select>
      </div>

      <div class="form-actions">
        <button type="submit" class="btn btn-primary" :disabled="loading">
          {{ isEditMode ? 'Update Task' : 'Create Task' }}
        </button>
        <router-link to="/" class="btn btn-secondary">Cancel</router-link>
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { useTaskStore } from '../stores/taskStore'

const route = useRoute()
const router = useRouter()
const taskStore = useTaskStore()

const loading = computed(() => taskStore.loading)
const error = computed(() => taskStore.error)

const isEditMode = computed(() => !!route.params.id)

const formData = reactive({
  title: '',
  description: '',
  status: 'TODO'
})

const errors = reactive({
  title: ''
})

const validateForm = () => {
  errors.title = ''
  
  if (!formData.title.trim()) {
    errors.title = 'Title is required'
    return false
  }
  
  if (formData.title.trim().length < 3) {
    errors.title = 'Title must be at least 3 characters'
    return false
  }
  
  return true
}

const submitForm = async () => {
  if (!validateForm()) {
    return
  }

  const taskData = {
    title: formData.title,
    description: formData.description,
    status: formData.status
  }

  if (isEditMode.value) {
    await taskStore.updateTask(route.params.id, taskData)
  } else {
    await taskStore.createTask(taskData)
  }

  if (!taskStore.error) {
    router.push('/')
  }
}

const loadTask = async () => {
  if (isEditMode.value) {
    const task = await taskStore.getTaskById(route.params.id)
    if (task) {
      formData.title = task.title
      formData.description = task.description || ''
      formData.status = task.status
    }
  }
}

onMounted(() => {
  loadTask()
})
</script>

<style scoped>
.task-form-container {
  padding: 20px;
  max-width: 600px;
  margin: 0 auto;
}

.form-header {
  margin-bottom: 30px;
  border-bottom: 2px solid #eee;
  padding-bottom: 20px;
}

.back-link {
  color: #007bff;
  text-decoration: none;
  font-size: 14px;
  margin-bottom: 10px;
  display: inline-block;
}

.back-link:hover {
  text-decoration: underline;
}

.form-header h1 {
  margin: 10px 0 0 0;
  font-size: 24px;
  color: #333;
}

.loading, .error {
  text-align: center;
  padding: 40px;
  font-size: 16px;
  color: #666;
}

.error {
  background-color: #f8d7da;
  color: #721c24;
  border: 1px solid #f5c6cb;
  border-radius: 4px;
}

.task-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-group label {
  font-weight: bold;
  color: #333;
  font-size: 14px;
}

.form-control {
  padding: 10px 12px;
  border: 1px solid #ccc;
  border-radius: 4px;
  font-size: 14px;
  font-family: inherit;
  transition: border-color 0.3s;
}

.form-control:focus {
  outline: none;
  border-color: #007bff;
  box-shadow: 0 0 0 3px rgba(0, 123, 255, 0.25);
}

.form-control[type="text"],
.form-control[type="email"] {
  min-height: 40px;
}

textarea.form-control {
  resize: vertical;
  min-height: 120px;
}

.error-message {
  color: #dc3545;
  font-size: 12px;
}

.form-actions {
  display: flex;
  gap: 10px;
  margin-top: 10px;
}

.btn {
  padding: 10px 20px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  text-decoration: none;
  display: inline-block;
  transition: background-color 0.3s;
  text-align: center;
}

.btn-primary {
  background-color: #007bff;
  color: white;
  flex: 1;
}

.btn-primary:hover {
  background-color: #0056b3;
}

.btn-primary:disabled {
  background-color: #ccc;
  cursor: not-allowed;
}

.btn-secondary {
  background-color: #6c757d;
  color: white;
  flex: 1;
}

.btn-secondary:hover {
  background-color: #545b62;
}
</style>
