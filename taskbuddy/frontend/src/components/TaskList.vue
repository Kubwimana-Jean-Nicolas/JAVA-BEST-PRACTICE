<template>
  <div class="task-list">
    <div class="filters">
      <button @click="currentFilter = null" :class="{ active: !currentFilter }">All</button>
      <button @click="currentFilter = 'TODO'" :class="{ active: currentFilter === 'TODO' }">To Do</button>
      <button @click="currentFilter = 'IN_PROGRESS'" :class="{ active: currentFilter === 'IN_PROGRESS' }">In Progress</button>
      <button @click="currentFilter = 'DONE'" :class="{ active: currentFilter === 'DONE' }">Done</button>
    </div>

    <div v-if="loading" class="loading">Loading tasks...</div>
    <div v-else-if="error" class="error">{{ error }}</div>
    <div v-else-if="filteredTasks.length === 0" class="no-tasks">
      No tasks found.
    </div>
    <div v-else>
      <TaskCard
        v-for="task in filteredTasks"
        :key="task.id"
        :task="task"
        @edit="handleEdit"
        @delete="handleDelete"
      />
    </div>
  </div>
</template>

<script>
import { useTaskStore } from '../stores/taskStore.js';
import TaskCard from './TaskCard.vue';

export default {
  name: 'TaskList',
  components: {
    TaskCard
  },
  data() {
    return {
      currentFilter: null
    };
  },
  computed: {
    taskStore() {
      return useTaskStore();
    },
    loading() {
      return this.taskStore.loading;
    },
    error() {
      return this.taskStore.error;
    },
    filteredTasks() {
      return this.taskStore.getTasksByStatus(this.currentFilter);
    }
  },
  methods: {
    handleEdit(task) {
      this.$emit('edit-task', task);
    },
    handleDelete(taskId) {
      if (confirm('Are you sure you want to delete this task?')) {
        this.taskStore.deleteTask(taskId);
      }
    }
  }
}
</script>

<style scoped>
.task-list {
  max-width: 800px;
  margin: 0 auto;
}

.filters {
  display: flex;
  gap: 8px;
  margin-bottom: 20px;
  flex-wrap: wrap;
}

.filters button {
  padding: 8px 16px;
  border: 1px solid #ddd;
  background: white;
  border-radius: 20px;
  cursor: pointer;
  transition: all 0.2s;
}

.filters button:hover {
  background: #f5f5f5;
}

.filters button.active {
  background: #1976d2;
  color: white;
  border-color: #1976d2;
}

.loading, .error, .no-tasks {
  text-align: center;
  padding: 40px;
  color: #666;
}

.error {
  color: #d32f2f;
}
</style>