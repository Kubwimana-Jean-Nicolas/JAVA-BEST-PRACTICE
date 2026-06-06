<template>
  <div class="task-list-container">
    <div class="header">
      <h1>Task Management System</h1>
      <router-link to="/new" class="btn btn-primary">+ New Task</router-link>
    </div>

    <div v-if="loading" class="loading">
      <p>Loading tasks...</p>
    </div>

    <div v-else-if="error" class="error">
      <p>Error: {{ error }}</p>
      <button @click="fetchTasks" class="btn btn-secondary">Retry</button>
    </div>

    <div v-else class="tasks-section">
      <div v-if="tasks.length === 0" class="empty-state">
        <p>No tasks yet. <router-link to="/new">Create one now!</router-link></p>
      </div>

      <div v-else>
        <!-- Statistics -->
        <div class="stats">
          <div class="stat-item">
            <span class="stat-label">To Do:</span>
            <span class="stat-value">{{ tasksByStatus.TODO }}</span>
          </div>
          <div class="stat-item">
            <span class="stat-label">In Progress:</span>
            <span class="stat-value">{{ tasksByStatus.IN_PROGRESS }}</span>
          </div>
          <div class="stat-item">
            <span class="stat-label">Done:</span>
            <span class="stat-value">{{ tasksByStatus.DONE }}</span>
          </div>
        </div>

        <!-- Tasks List -->
        <div class="tasks-list">
          <div
            v-for="task in tasks"
            :key="task.id"
            class="task-card"
            :class="`status-${task.status.toLowerCase()}`"
          >
            <div class="task-content">
              <h3>{{ task.title }}</h3>
              <p v-if="task.description" class="description">{{ task.description }}</p>
              <div class="task-meta">
                <span class="status-badge">{{ task.status }}</span>
                <span class="date">{{ formatDate(task.createdAt) }}</span>
              </div>
            </div>

            <div class="task-actions">
              <router-link :to="`/edit/${task.id}`" class="btn btn-sm btn-edit">
                Edit
              </router-link>
              <button
                @click="deleteTaskConfirm(task.id)"
                class="btn btn-sm btn-delete"
              >
                Delete
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed, onMounted } from 'vue'
import { useTaskStore } from '../stores/taskStore'
import { useRouter } from 'vue-router'

const taskStore = useTaskStore()
const router = useRouter()

const tasks = computed(() => taskStore.tasks)
const loading = computed(() => taskStore.loading)
const error = computed(() => taskStore.error)
const tasksByStatus = computed(() => taskStore.tasksByStatus)

const fetchTasks = async () => {
  await taskStore.fetchTasks()
}

const deleteTaskConfirm = async (id) => {
  if (confirm('Are you sure you want to delete this task?')) {
    await taskStore.deleteTask(id)
  }
}

const formatDate = (dateString) => {
  const date = new Date(dateString)
  return date.toLocaleDateString() + ' ' + date.toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
}

onMounted(() => {
  fetchTasks()
})
</script>

<style scoped>
.task-list-container {
  padding: 20px;
  max-width: 1200px;
  margin: 0 auto;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  border-bottom: 2px solid #eee;
  padding-bottom: 20px;
}

.header h1 {
  margin: 0;
  font-size: 28px;
  color: #333;
}

.btn {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 14px;
  text-decoration: none;
  display: inline-block;
  transition: background-color 0.3s;
}

.btn-primary {
  background-color: #007bff;
  color: white;
}

.btn-primary:hover {
  background-color: #0056b3;
}

.btn-secondary {
  background-color: #6c757d;
  color: white;
}

.btn-secondary:hover {
  background-color: #545b62;
}

.btn-sm {
  padding: 6px 12px;
  font-size: 12px;
}

.btn-edit {
  background-color: #28a745;
  color: white;
  margin-right: 8px;
}

.btn-edit:hover {
  background-color: #218838;
}

.btn-delete {
  background-color: #dc3545;
  color: white;
}

.btn-delete:hover {
  background-color: #c82333;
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

.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: #666;
  font-size: 16px;
}

.empty-state a {
  color: #007bff;
  text-decoration: none;
}

.empty-state a:hover {
  text-decoration: underline;
}

.stats {
  display: flex;
  gap: 20px;
  margin-bottom: 30px;
  justify-content: center;
}

.stat-item {
  padding: 12px 24px;
  background-color: #f5f5f5;
  border-radius: 4px;
  display: flex;
  gap: 8px;
  align-items: center;
}

.stat-label {
  font-weight: bold;
  color: #555;
}

.stat-value {
  font-size: 18px;
  font-weight: bold;
  color: #007bff;
}

.tasks-list {
  display: grid;
  gap: 15px;
}

.task-card {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  padding: 16px;
  border: 1px solid #ddd;
  border-left: 4px solid #999;
  border-radius: 4px;
  background-color: #fff;
  transition: box-shadow 0.3s;
}

.task-card:hover {
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.task-card.status-todo {
  border-left-color: #dc3545;
}

.task-card.status-in_progress {
  border-left-color: #ffc107;
}

.task-card.status-done {
  border-left-color: #28a745;
}

.task-content {
  flex: 1;
}

.task-content h3 {
  margin: 0 0 8px 0;
  font-size: 18px;
  color: #333;
}

.task-content .description {
  margin: 8px 0;
  color: #666;
  font-size: 14px;
}

.task-meta {
  display: flex;
  gap: 12px;
  margin-top: 10px;
  align-items: center;
}

.status-badge {
  display: inline-block;
  padding: 4px 12px;
  border-radius: 20px;
  font-size: 12px;
  font-weight: bold;
  color: white;
  background-color: #999;
}

.status-todo .status-badge {
  background-color: #dc3545;
}

.status-in_progress .status-badge {
  background-color: #ffc107;
  color: #333;
}

.status-done .status-badge {
  background-color: #28a745;
}

.date {
  font-size: 12px;
  color: #999;
}

.task-actions {
  display: flex;
  gap: 8px;
  margin-left: 16px;
}
</style>
