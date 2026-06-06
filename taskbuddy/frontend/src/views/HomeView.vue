<template>
  <div class="home-view">
    <header class="app-header">
      <h1>Task Manager</h1>
      <button @click="showForm = true" class="btn-add">➕ Add Task</button>
    </header>

    <TaskList @edit-task="handleEditTask" />

    <TaskForm
      v-if="showForm"
      :task="editingTask"
      @close="closeForm"
      @saved="handleTaskSaved"
    />
  </div>
</template>

<script>
import { useTaskStore } from '../stores/taskStore.js';
import TaskList from '../components/TaskList.vue';
import TaskForm from '../components/TaskForm.vue';

export default {
  name: 'HomeView',
  components: {
    TaskList,
    TaskForm
  },
  data() {
    return {
      showForm: false,
      editingTask: null
    };
  },
  mounted() {
    const taskStore = useTaskStore();
    taskStore.fetchTasks();
  },
  methods: {
    handleEditTask(task) {
      this.editingTask = task;
      this.showForm = true;
    },
    closeForm() {
      this.showForm = false;
      this.editingTask = null;
    },
    handleTaskSaved() {
      // Tasks are updated in the store, no need to do anything here
    }
  }
}
</script>

<style scoped>
.home-view {
  padding: 20px;
  min-height: 100vh;
  background: #f9f9f9;
}

.app-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 1px solid #ddd;
}

.app-header h1 {
  margin: 0;
  color: #333;
}

.btn-add {
  background: #1976d2;
  color: white;
  border: none;
  padding: 12px 24px;
  border-radius: 6px;
  cursor: pointer;
  font-size: 16px;
  font-weight: 500;
  transition: background 0.2s;
}

.btn-add:hover {
  background: #1565c0;
}
</style>