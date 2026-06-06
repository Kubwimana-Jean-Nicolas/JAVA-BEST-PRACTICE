import { defineStore } from 'pinia';
import { taskApi } from '../api/taskApi.js';

export const useTaskStore = defineStore('task', {
  state: () => ({
    tasks: [],
    loading: false,
    error: null
  }),

  getters: {
    getTasksByStatus: (state) => (status) => {
      if (!status) return state.tasks;
      return state.tasks.filter(task => task.status === status);
    }
  },

  actions: {
    async fetchTasks() {
      this.loading = true;
      this.error = null;
      try {
        this.tasks = await taskApi.getAllTasks();
      } catch (error) {
        this.error = error.message;
        console.error('Error fetching tasks:', error);
      } finally {
        this.loading = false;
      }
    },

    async createTask(task) {
      try {
        const duplicate = this.tasks.some(t =>
          t.title === task.title && t.description === task.description
        );

        if (duplicate) {
          const duplicateError = new Error('A task with the same title and description already exists.');
          duplicateError.duplicate = true;
          throw duplicateError;
        }

        const newTask = await taskApi.createTask(task);
        this.tasks.push(newTask);
        return newTask;
      } catch (error) {
        this.error = error.message;
        throw error;
      }
    },

    async updateTask(id, updatedTask) {
      try {
        const task = await taskApi.updateTask(id, updatedTask);
        const index = this.tasks.findIndex(t => t.id === id);
        if (index !== -1) {
          this.tasks[index] = task;
        }
        return task;
      } catch (error) {
        this.error = error.message;
        throw error;
      }
    },

    async deleteTask(id) {
      try {
        await taskApi.deleteTask(id);
        this.tasks = this.tasks.filter(task => task.id !== id);
      } catch (error) {
        this.error = error.message;
        throw error;
      }
    }
  }
});