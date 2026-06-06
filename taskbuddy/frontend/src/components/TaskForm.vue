<template>
  <div class="task-form-overlay" @click="$emit('close')">
    <div class="task-form" @click.stop>
      <h2>{{ isEditing ? 'Edit Task' : 'Create New Task' }}</h2>

      <form @submit.prevent="handleSubmit">
        <div class="form-group">
          <label for="title">Title</label>
          <input
            id="title"
            v-model="form.title"
            type="text"
            required
            placeholder="Enter task title"
          />
        </div>
        <div v-if="error" class="form-error">{{ error }}</div>

        <div class="form-group">
          <label for="description">Description</label>
          <textarea
            id="description"
            v-model="form.description"
            rows="4"
            placeholder="Enter task description"
          ></textarea>
        </div>

        <div class="form-group">
          <label for="priority">Priority</label>
          <select id="priority" v-model="form.priority" required>
            <option value="LOW">Low</option>
            <option value="MEDIUM">Medium</option>
            <option value="HIGH">High</option>
          </select>
        </div>

        <div class="form-group">
          <label for="status">Status</label>
          <select id="status" v-model="form.status" required>
            <option value="TODO">To Do</option>
            <option value="IN_PROGRESS">In Progress</option>
            <option value="DONE">Done</option>
          </select>
        </div>

        <div class="form-actions">
          <button type="button" @click="$emit('close')" class="btn-cancel">Cancel</button>
          <button type="submit" :disabled="loading" class="btn-submit">
            {{ loading ? 'Saving...' : (isEditing ? 'Update' : 'Create') }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script>
import { useTaskStore } from '../stores/taskStore.js';

export default {
  name: 'TaskForm',
  props: {
    task: {
      type: Object,
      default: null
    }
  },
  emits: ['close', 'saved'],
  data() {
    return {
      form: {
        title: '',
        description: '',
        priority: 'MEDIUM',
        status: 'TODO'
      },
      loading: false,
      error: null
    };
  },
  computed: {
    isEditing() {
      return !!this.task;
    }
  },
  mounted() {
    if (this.isEditing) {
      this.form = { ...this.task };
    }
  },
  methods: {
    async handleSubmit() {
      this.loading = true;
      this.error = null;
      try {
        const taskStore = useTaskStore();
        if (this.isEditing) {
          await taskStore.updateTask(this.task.id, this.form);
        } else {
          await taskStore.createTask(this.form);
        }
        this.$emit('saved');
        this.$emit('close');
      } catch (error) {
        console.error('Error saving task:', error);
        if (error.response && error.response.status === 409) {
          this.error = error.response.data?.error || 'Duplicate task already exists.';
        } else if (error.duplicate) {
          this.error = error.message;
        } else {
          this.error = 'Error saving task. Please try again.';
        }
      } finally {
        this.loading = false;
      }
    }
  }
}
</script>

<style scoped>
.task-form-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 1000;
}

.task-form {
  background: white;
  border-radius: 8px;
  padding: 24px;
  width: 90%;
  max-width: 500px;
  max-height: 90vh;
  overflow-y: auto;
}

.task-form h2 {
  margin-top: 0;
  color: #333;
}

.form-group {
  margin-bottom: 16px;
}

.form-group label {
  display: block;
  margin-bottom: 4px;
  font-weight: 500;
  color: #555;
}

.form-group input,
.form-group select,
.form-group textarea {
  width: 100%;
  padding: 8px 12px;
  border: 1px solid #ddd;
  border-radius: 4px;
  font-size: 16px;
}

.form-group textarea {
  resize: vertical;
  min-height: 80px;
}

.form-actions {
  display: flex;
  gap: 12px;
  justify-content: flex-end;
  margin-top: 24px;
}

.btn-cancel, .btn-submit {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  font-size: 16px;
  transition: background 0.2s;
}

.btn-cancel {
  background: #f5f5f5;
  color: #666;
}

.btn-cancel:hover {
  background: #e0e0e0;
}

.btn-submit {
  background: #1976d2;
  color: white;
}

.btn-submit:hover:not(:disabled) {
  background: #1565c0;
}

.form-error {
  margin-bottom: 16px;
  padding: 10px 14px;
  border-radius: 4px;
  background: #fdecea;
  color: #b71c1c;
  border: 1px solid #f5c6cb;
}

.btn-submit:disabled {
  background: #ccc;
  cursor: not-allowed;
}
</style>