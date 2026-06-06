<template>
  <div class="task-card">
    <div class="task-header">
      <h3>{{ task.title }}</h3>
      <div class="task-actions">
        <button @click="$emit('edit', task)" class="btn-edit">✏️</button>
        <button @click="$emit('delete', task.id)" class="btn-delete">🗑️</button>
      </div>
    </div>
    <p class="task-description">{{ task.description }}</p>
    <div class="task-meta">
      <span class="priority" :class="`priority-${task.priority.toLowerCase()}`">
        {{ task.priority }}
      </span>
      <span class="status" :class="`status-${task.status.toLowerCase().replace('_', '-')}`">
        {{ task.status.replace('_', ' ') }}
      </span>
    </div>
  </div>
</template>

<script>
export default {
  name: 'TaskCard',
  props: {
    task: {
      type: Object,
      required: true
    }
  },
  emits: ['edit', 'delete']
}
</script>

<style scoped>
.task-card {
  border: 1px solid #ddd;
  border-radius: 8px;
  padding: 16px;
  margin-bottom: 12px;
  background: white;
  box-shadow: 0 2px 4px rgba(0,0,0,0.1);
}

.task-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 8px;
}

.task-header h3 {
  margin: 0;
  color: #333;
}

.task-actions {
  display: flex;
  gap: 8px;
}

.btn-edit, .btn-delete {
  background: none;
  border: none;
  cursor: pointer;
  font-size: 16px;
  padding: 4px;
  border-radius: 4px;
}

.btn-edit:hover {
  background: #e3f2fd;
}

.btn-delete:hover {
  background: #ffebee;
}

.task-description {
  color: #666;
  margin: 8px 0;
  line-height: 1.4;
}

.task-meta {
  display: flex;
  gap: 12px;
  font-size: 14px;
}

.priority {
  padding: 4px 8px;
  border-radius: 12px;
  font-weight: bold;
  text-transform: uppercase;
}

.priority-low {
  background: #e8f5e8;
  color: #2e7d32;
}

.priority-medium {
  background: #fff3e0;
  color: #f57c00;
}

.priority-high {
  background: #ffebee;
  color: #c62828;
}

.status {
  padding: 4px 8px;
  border-radius: 12px;
  font-weight: bold;
}

.status-todo {
  background: #f3e5f5;
  color: #7b1fa2;
}

.status-in-progress {
  background: #e3f2fd;
  color: #1976d2;
}

.status-done {
  background: #e8f5e8;
  color: #388e3c;
}
</style>