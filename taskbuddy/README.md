# TaskBuddy - Full-Stack Task Management Application

## 📋 Project Overview

TaskBuddy is a complete full-stack web application for managing tasks. It demonstrates modern web development practices with a Vue.js frontend and Spring Boot backend, featuring CRUD operations, status filtering, and responsive design.

### 🎯 Key Features
- ✅ Create, Read, Update, Delete tasks
- 🔍 Filter tasks by status (TODO, IN_PROGRESS, DONE)
- 📱 Responsive design
- 🔄 Real-time state management
- 🌐 RESTful API architecture

---

## 🏗️ Architecture

### System Architecture
```
┌─────────────────┐    HTTP/REST    ┌─────────────────┐
│   Vue.js        │◄──────────────►│  Spring Boot    │
│   Frontend      │                │   Backend       │
│   (Port 5173)   │                │  (Port 8080)    │
└─────────────────┘                └─────────────────┘
                                         │
                                         ▼
                                ┌─────────────────┐
                                │   MongoDB Atlas │
                                │   (Cloud DB)    │
                                └─────────────────┘
```

### Project Structure
```
taskbuddy/
├── backend/                    # Spring Boot Application
│   ├── src/main/java/com/example/taskbuddy/
│   │   ├── controller/         # REST API Controllers
│   │   ├── model/             # Data Models (Task)
│   │   ├── repository/        # MongoDB Repositories
│   │   ├── service/           # Business Logic
│   │   ├── enums/             # Status & Priority Enums
│   │   └── exception/         # Global Exception Handling
│   ├── src/main/resources/
│   │   └── application.properties  # Configuration
│   └── pom.xml                # Maven Dependencies
│
└── frontend/                   # Vue.js Application
    ├── src/
    │   ├── api/               # API Layer (Axios)
    │   ├── stores/            # State Management (Pinia)
    │   ├── components/        # Vue Components
    │   ├── views/             # Page Components
    │   ├── App.vue            # Root Component
    │   ├── main.js            # Application Entry
    │   └── style.css          # Global Styles
    ├── package.json           # NPM Dependencies
    └── vite.config.js         # Vite Configuration
```

---

## 🛠️ Technologies Used

### Backend
- **Java 17** - Programming language
- **Spring Boot 3.5** - Framework for building REST APIs
- **Spring Data MongoDB** - MongoDB integration
- **MongoDB Atlas** - Cloud database
- **Maven** - Dependency management and build tool

### Frontend
- **Vue.js 3** - Progressive JavaScript framework
- **Pinia** - State management library
- **Vue Router 4** - Official routing library
- **Axios** - HTTP client for API calls
- **Vite** - Fast build tool and development server

### Development Tools
- **VS Code** - Code editor
- **Git** - Version control
- **Node.js & NPM** - JavaScript runtime and package manager

---

## 🔧 Backend Implementation

### 1. Data Model (`Task.java`)

```java
@Document(collection = "tasks")
public class Task {
    @Id
    private String id;
    private String title;
    private String description;
    private Priority priority;  // LOW, MEDIUM, HIGH
    private Status status;      // TODO, IN_PROGRESS, DONE

    // Constructors, getters, setters
}
```

**Explanation:**
- `@Document` - Marks this class as a MongoDB document
- `@Id` - Specifies the primary key field
- Uses enums for `Priority` and `Status` to ensure data consistency

### 2. Enums

**Priority.java:**
```java
public enum Priority {
    LOW, MEDIUM, HIGH
}
```

**Status.java:**
```java
public enum Status {
    TODO, IN_PROGRESS, DONE
}
```

### 3. Repository Layer (`TaskRepository.java`)

```java
@Repository
public interface TaskRepository extends MongoRepository<Task, String> {
    // Spring Data MongoDB provides CRUD operations automatically
}
```

**Explanation:**
- Extends `MongoRepository` which provides basic CRUD operations
- No implementation needed - Spring Boot generates it automatically

### 4. Service Layer (`TaskService.java`)

```java
@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    public Task findById(String id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
    }

    public Task save(Task task) {
        return taskRepository.save(task);
    }

    public Task update(String id, Task task) {
        Task existing = findById(id);
        existing.setTitle(task.getTitle());
        existing.setDescription(task.getDescription());
        existing.setPriority(task.getPriority());
        existing.setStatus(task.getStatus());
        return taskRepository.save(existing);
    }

    public void delete(String id) {
        taskRepository.deleteById(id);
    }
}
```

**Explanation:**
- Contains business logic
- Handles data validation and error handling
- Acts as intermediary between controller and repository

### 5. Controller Layer (`TaskController.java`)

```java
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "http://localhost:5173")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping
    public List<Task> getAllTasks() {
        return taskService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable String id) {
        return ResponseEntity.ok(taskService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task createdTask = taskService.save(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable String id, @RequestBody Task task) {
        return ResponseEntity.ok(taskService.update(id, task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable String id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
```

**Explanation:**
- `@RestController` - Combines @Controller and @ResponseBody
- `@RequestMapping("/api/tasks")` - Base URL for all endpoints
- `@CrossOrigin` - Enables CORS for frontend requests
- HTTP methods map to CRUD operations

### 6. Configuration (`application.properties`)

```properties
server.port=8080
spring.data.mongodb.uri=mongodb+srv://username:password@cluster.mongodb.net/dbname
logging.level.org.springframework.data.mongodb=DEBUG
```

---

## 🎨 Frontend Implementation

### 1. API Layer (`taskApi.js`)

```javascript
import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api/tasks';

export const taskApi = {
  async getAllTasks() {
    const response = await axios.get(API_BASE_URL);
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
```

**Explanation:**
- Centralized API calls using Axios
- Each function corresponds to a backend endpoint
- Handles HTTP requests and responses

### 2. State Management (`taskStore.js`)

```javascript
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
    },
    todoTasks: (state) => state.tasks.filter(task => task.status === 'TODO'),
    inProgressTasks: (state) => state.tasks.filter(task => task.status === 'IN_PROGRESS'),
    doneTasks: (state) => state.tasks.filter(task => task.status === 'DONE')
  },

  actions: {
    async fetchTasks() {
      this.loading = true;
      try {
        this.tasks = await taskApi.getAllTasks();
      } catch (error) {
        this.error = error.message;
      } finally {
        this.loading = false;
      }
    },

    async createTask(task) {
      try {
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
```

**Explanation:**
- Pinia store manages application state
- State: tasks array, loading, error
- Getters: computed properties for filtering
- Actions: async functions for API calls and state updates

### 3. Components

#### TaskCard.vue
```vue
<template>
  <div class="task-card">
    <div class="task-header">
      <h3>{{ task.title }}</h3>
      <div class="task-actions">
        <button @click="$emit('edit', task)">✏️</button>
        <button @click="$emit('delete', task.id)">🗑️</button>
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
    task: Object
  },
  emits: ['edit', 'delete']
}
</script>
```

**Explanation:**
- Displays individual task information
- Emits events for edit and delete actions
- Uses dynamic CSS classes for styling

#### TaskList.vue
```vue
<template>
  <div class="task-list">
    <div class="filters">
      <button @click="currentFilter = null" :class="{ active: !currentFilter }">
        All
      </button>
      <button @click="currentFilter = 'TODO'" :class="{ active: currentFilter === 'TODO' }">
        To Do
      </button>
      <!-- More filter buttons -->
    </div>

    <div v-if="loading">Loading tasks...</div>
    <div v-else-if="error">{{ error }}</div>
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
  components: { TaskCard },
  data() {
    return { currentFilter: null };
  },
  computed: {
    taskStore() { return useTaskStore(); },
    loading() { return this.taskStore.loading; },
    error() { return this.taskStore.error; },
    filteredTasks() { return this.taskStore.getTasksByStatus(this.currentFilter); }
  },
  methods: {
    handleEdit(task) { this.$emit('edit-task', task); },
    handleDelete(taskId) {
      if (confirm('Delete task?')) {
        this.taskStore.deleteTask(taskId);
      }
    }
  }
}
</script>
```

#### TaskForm.vue
```vue
<template>
  <div class="task-form-overlay" @click="$emit('close')">
    <div class="task-form" @click.stop>
      <h2>{{ isEditing ? 'Edit Task' : 'Create New Task' }}</h2>
      <form @submit.prevent="handleSubmit">
        <div class="form-group">
          <label>Title</label>
          <input v-model="form.title" required />
        </div>
        <div class="form-group">
          <label>Description</label>
          <textarea v-model="form.description" rows="4"></textarea>
        </div>
        <div class="form-group">
          <label>Priority</label>
          <select v-model="form.priority" required>
            <option value="LOW">Low</option>
            <option value="MEDIUM">Medium</option>
            <option value="HIGH">High</option>
          </select>
        </div>
        <div class="form-group">
          <label>Status</label>
          <select v-model="form.status" required>
            <option value="TODO">To Do</option>
            <option value="IN_PROGRESS">In Progress</option>
            <option value="DONE">Done</option>
          </select>
        </div>
        <div class="form-actions">
          <button type="button" @click="$emit('close')">Cancel</button>
          <button type="submit" :disabled="loading">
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
  props: { task: Object },
  emits: ['close', 'saved'],
  data() {
    return {
      form: { title: '', description: '', priority: 'MEDIUM', status: 'TODO' },
      loading: false
    };
  },
  computed: {
    isEditing() { return !!this.task; }
  },
  mounted() {
    if (this.isEditing) {
      this.form = { ...this.task };
    }
  },
  methods: {
    async handleSubmit() {
      this.loading = true;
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
        alert('Error saving task');
      } finally {
        this.loading = false;
      }
    }
  }
}
</script>
```

#### HomeView.vue
```vue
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
  components: { TaskList, TaskForm },
  data() {
    return { showForm: false, editingTask: null };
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
      // Tasks updated in store
    }
  }
}
</script>
```

### 4. Application Setup

**main.js:**
```javascript
import { createApp } from 'vue';
import { createPinia } from 'pinia';
import { createRouter, createWebHistory } from 'vue-router';
import './style.css';
import App from './App.vue';
import HomeView from './views/HomeView.vue';

const router = createRouter({
  history: createWebHistory(),
  routes: [{ path: '/', name: 'Home', component: HomeView }]
});

const app = createApp(App);
app.use(createPinia());
app.use(router);
app.mount('#app');
```

**App.vue:**
```vue
<template>
  <div id="app">
    <router-view />
  </div>
</template>

<script>
export default {
  name: 'App'
}
</script>
```

---

## 🚀 How to Run the Application

### Prerequisites
- Java 17 or higher
- Node.js 16 or higher
- MongoDB Atlas account (or local MongoDB)

### Backend Setup
```bash
cd backend
./mvnw.cmd spring-boot:run
```
Server starts on `http://localhost:8080`

### Frontend Setup
```bash
cd frontend
npm install
npm run dev
```
Application runs on `http://localhost:5173`

### Access the Application
Open `http://localhost:5173` in your browser

---

## 📡 API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| POST | `/api/tasks` | Create new task |
| PUT | `/api/tasks/{id}` | Update existing task |
| DELETE | `/api/tasks/{id}` | Delete task |

### Sample API Request/Response

**Create Task (POST /api/tasks):**
```json
{
  "title": "Complete project documentation",
  "description": "Write comprehensive README and code explanations",
  "priority": "HIGH",
  "status": "IN_PROGRESS"
}
```

**Response:**
```json
{
  "id": "507f1f77bcf86cd799439011",
  "title": "Complete project documentation",
  "description": "Write comprehensive README and code explanations",
  "priority": "HIGH",
  "status": "IN_PROGRESS"
}
```

---

## 🎓 Learning Outcomes

This project demonstrates:

1. **Full-Stack Development**: Combining frontend and backend technologies
2. **RESTful API Design**: Proper HTTP methods and status codes
3. **State Management**: Using Pinia for reactive state in Vue.js
4. **Database Integration**: MongoDB with Spring Data
5. **Component Architecture**: Reusable Vue components
6. **Error Handling**: Comprehensive error management
7. **Modern JavaScript**: ES6+ features and async/await
8. **Build Tools**: Maven for Java, Vite for JavaScript

---

## 📚 Additional Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Vue.js Guide](https://vuejs.org/guide/)
- [Pinia Documentation](https://pinia.vuejs.org/)
- [MongoDB Documentation](https://docs.mongodb.com/)
- [Axios Documentation](https://axios-http.com/docs/)

---

## 🔄 Data Flow Schema

### Complete Data Flow Architecture

```
┌─────────────┐     ┌─────────────┐     ┌─────────────┐     ┌─────────────┐
│   User      │     │   Vue.js    │     │ Spring Boot │     │  MongoDB    │
│  Interface │     │  Frontend   │     │   Backend   │     │   Database  │
└──────┬──────┘     └──────┬──────┘     └──────┬──────┘     └──────┬──────┘
       │                   │                   │                   │
       │ 1. User Action    │                   │                   │
       │ (Click, Type)     │                   │                   │
       ▼                   │                   │                   │
┌─────────────┐           │                   │                   │
│   Vue       │           │                   │                   │
│ Components │           │                   │                   │
│ (TaskForm, │           │                   │                   │
│ TaskCard)  │           │                   │                   │
└──────┬──────┘           │                   │                   │
       │                   │                   │                   │
       │ 2. Component      │                   │                   │
       │ Event Emission    │                   │                   │
       ▼                   │                   │                   │
┌─────────────┐           │                   │                   │
│   Pinia     │           │                   │                   │
│   Store     │           │                   │                   │
│ (taskStore) │           │                   │                   │
└──────┬──────┘           │                   │                   │
       │                   │                   │                   │
       │ 3. State Update   │                   │                   │
       │ / API Call        │                   │                   │
       ▼                   │                   │                   │
┌─────────────┐           │                   │                   │
│   Axios     │           │                   │                   │
│   HTTP      │           │                   │                   │
│  Client     │           │                   │                   │
└──────┬──────┘           │                   │                   │
       │                   │                   │                   │
       │ 4. HTTP Request   │                   │                   │
       │ (GET/POST/PUT/DELETE)                 │                   │
       │═══════════════════════════════════════▶│                   │
       │                   │ 5. Request        │                   │
       │                   │ Processing        │                   │
       ▼                   ▼                   │                   │
                                             ┌─────────────┐       │
                                             │ Controller  │       │
                                             │ (TaskController)    │
                                             └──────┬──────┘       │
                                                    │               │
                                                    │ 6. Route to   │
                                                    │ Service Layer │
                                                    ▼               │
                                             ┌─────────────┐       │
                                             │   Service   │       │
                                             │ (TaskService)       │
                                             └──────┬──────┘       │
                                                    │               │
                                                    │ 7. Business   │
                                                    │ Logic &       │
                                                    │ Validation    │
                                                    ▼               │
                                             ┌─────────────┐       │
                                             │ Repository  │       │
                                             │ (TaskRepository)    │
                                             └──────┬──────┘       │
                                                    │               │
                                                    │ 8. Database   │
                                                    │ Query         │
                                                    │ (CRUD)        │
                                                    ▼               │
┌─────────────┐     ┌─────────────┐     ┌─────────────┐       │
│   Response  │◄────│   Response  │◄────│   Response  │◄──────┘
│   to User   │     │   to Vue    │     │   to Axios  │
└─────────────┘     └─────────────┘     └─────────────┘
```

### Detailed CRUD Operation Flow

#### CREATE Operation (Adding New Task)
```
User → Vue Component → Pinia Store → Axios → HTTP POST
    ↓
Spring Controller → Service → Repository → MongoDB
    ↓
Response: Task with ID ← Repository ← Service ← Controller
    ↓
Axios ← HTTP Response ← Vue Store ← Component ← UI Update
```

#### READ Operation (Fetching Tasks)
```
User → Vue Component → Pinia Store → Axios → HTTP GET
    ↓
Spring Controller → Service → Repository → MongoDB Query
    ↓
Response: Task List ← Repository ← Service ← Controller
    ↓
Axios ← HTTP Response ← Vue Store ← Component ← UI Render
```

#### UPDATE Operation (Editing Task)
```
User → Vue Component → Pinia Store → Axios → HTTP PUT
    ↓
Spring Controller → Service → Repository → MongoDB Update
    ↓
Response: Updated Task ← Repository ← Service ← Controller
    ↓
Axios ← HTTP Response ← Vue Store ← Component ← UI Update
```

#### DELETE Operation (Removing Task)
```
User → Vue Component → Pinia Store → Axios → HTTP DELETE
    ↓
Spring Controller → Service → Repository → MongoDB Delete
    ↓
Response: Success ← Repository ← Service ← Controller
    ↓
Axios ← HTTP Response ← Vue Store ← Component ← UI Update
```

### State Management Flow

```
┌─────────────────┐
│   User Action   │
│ (Button Click)  │
└─────────┬───────┘
          │
          ▼
┌─────────────────┐     ┌─────────────────┐
│   Vue Component │     │   Emit Event    │
│   (TaskList.vue)│────▶│                 │
└─────────┬───────┘     └─────────────────┘
          │
          ▼
┌─────────────────┐     ┌─────────────────┐
│   Pinia Store   │     │   Update State  │
│ (taskStore.js)  │────▶│   (loading: true)│
└─────────┬───────┘     └─────────────────┘
          │
          ▼
┌─────────────────┐     ┌─────────────────┐
│   API Call      │     │   HTTP Request  │
│   (taskApi.js)  │────▶│   to Backend    │
└─────────┬───────┘     └─────────────────┘
          │
          ▼
┌─────────────────┐     ┌─────────────────┐
│   Backend       │     │   Process       │
│   Processing    │────▶│   Request       │
└─────────┬───────┘     └─────────────────┘
          │
          ▼
┌─────────────────┐     ┌─────────────────┐
│   Response      │◄────│   Send Data     │
│   Received      │     │   Back          │
└─────────┬───────┘     └─────────────────┘
          │
          ▼
┌─────────────────┐     ┌─────────────────┐
│   Store Update  │     │   Update tasks  │
│                 │────▶│   array         │
└─────────┬───────┘     └─────────────────┘
          │
          ▼
┌─────────────────┐     ┌─────────────────┐
│   Reactive UI   │     │   Auto Update   │
│   Update        │────▶│   Components    │
└─────────────────┘     └─────────────────┘
```

### Data Transformation Flow

```
Raw User Input
      ↓
Vue Component Validation
      ↓
Form Data Object
      ↓
Pinia Store Action
      ↓
Axios HTTP Request
      ↓
JSON Serialization
      ↓
Spring @RequestBody
      ↓
Task Model Object
      ↓
Service Layer Processing
      ↓
Repository Save/Update
      ↓
MongoDB Document
      ↓
Database Storage
      ↓
Query Result
      ↓
Repository Response
      ↓
Service Response
      ↓
Controller Response
      ↓
JSON Response
      ↓
HTTP Response
      ↓
Axios Response
      ↓
Pinia Store Update
      ↓
Reactive UI Update
      ↓
User Sees Changes
```

### Error Handling Flow

```
Error Occurs
      ↓
Try-Catch Block
      ↓
Error Object Created
      ↓
Store Error State Set
      ↓
UI Error Display
      ↓
User Notification
      ↓
Error Logging
      ↓
Optional: Retry Logic
```

### Filter Operation Flow

```
User Clicks Filter Button
      ↓
Vue Component Updates currentFilter
      ↓
Computed Property Triggers
      ↓
Pinia Getter Called
      ↓
Array Filtering Logic
      ↓
Filtered Task List
      ↓
v-for Rerenders
      ↓
UI Updates Instantly
```

---

*This documentation was generated for educational purposes to help explain the TaskBuddy project implementation in detail.*</content>
<parameter name="filePath">c:\JAVA BEST PRACTICE\taskbuddy\README.md