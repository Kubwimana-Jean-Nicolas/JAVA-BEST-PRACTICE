# Project Overview & File Structure

## Complete Project Structure

```
fullstack-project/
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/app/
│   │       │   ├── config/
│   │       │   │   └── CorsConfig.java              ← CORS configuration for frontend
│   │       │   ├── controller/
│   │       │   │   └── TaskController.java          ← REST API endpoints
│   │       │   ├── entity/
│   │       │   │   ├── Task.java                    ← Task JPA Entity
│   │       │   │   └── TaskStatus.java              ← Task Status enum
│   │       │   ├── repository/
│   │       │   │   └── TaskRepository.java          ← JPA Repository interface
│   │       │   ├── service/
│   │       │   │   └── TaskService.java             ← Business logic layer
│   │       │   └── TaskManagementApplication.java   ← Spring Boot main class
│   │       └── resources/
│   │           └── application.properties           ← Spring Boot configuration
│   │
│   ├── pom.xml                                      ← Maven dependencies & build config
│   ├── .gitignore
│   └── target/                                      ← Compiled classes (generated)
│
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   │   └── (future reusable components)
│   │   ├── router/
│   │   │   └── index.js                             ← Vue Router configuration
│   │   ├── services/
│   │   │   └── api.js                               ← Axios API client & interceptors
│   │   ├── stores/
│   │   │   └── taskStore.js                         ← Pinia store (state management)
│   │   ├── views/
│   │   │   ├── TaskList.vue                         ← Task list page & dashboard
│   │   │   └── TaskForm.vue                         ← Create/Edit task page
│   │   ├── App.vue                                  ← Root Vue component
│   │   └── main.js                                  ← Vue app entry point
│   │
│   ├── index.html                                   ← HTML entry point
│   ├── package.json                                 ← NPM dependencies
│   ├── vite.config.js                               ← Vite build configuration
│   ├── .gitignore
│   ├── .eslintignore
│   ├── node_modules/                                ← Dependencies (generated)
│   └── dist/                                        ← Production build (generated)
│
├── README.md                                        ← Full project documentation
├── QUICKSTART.md                                    ← Quick start guide (2 min setup)
├── WINDOWS_SETUP.md                                 ← Windows prerequisites guide
└── PROJECT_OVERVIEW.md                              ← This file

```

## File Descriptions

### Backend Files

#### Core Configuration
- **`pom.xml`** - Maven configuration with all dependencies (Spring Boot, JPA, H2, Lombok)
- **`application.properties`** - Spring Boot configuration (port, database, logging)

#### Application Entry Point
- **`TaskManagementApplication.java`** - Main Spring Boot application class

#### Entity Layer
- **`Task.java`** - JPA Entity representing a task with all properties
  - Fields: id, title, description, status, createdAt, updatedAt
  - Auto-generated ID with GenerationType.IDENTITY
  - Timestamps with @PreUpdate annotation
  
- **`TaskStatus.java`** - Enum with three states: TODO, IN_PROGRESS, DONE

#### Repository Layer
- **`TaskRepository.java`** - Spring Data JPA interface extending JpaRepository
  - Provides CRUD operations automatically
  - Custom queries can be added here if needed

#### Service Layer
- **`TaskService.java`** - Business logic layer with methods:
  - `getAllTasks()` - Retrieve all tasks
  - `getTaskById(Long id)` - Get single task
  - `createTask(Task task)` - Create new task
  - `updateTask(Long id, Task taskDetails)` - Update existing task
  - `deleteTask(Long id)` - Delete a task

#### Controller Layer
- **`TaskController.java`** - REST API endpoints
  - `@GetMapping` - GET /api/tasks (all tasks)
  - `@GetMapping("/{id}")` - GET /api/tasks/{id} (single task)
  - `@PostMapping` - POST /api/tasks (create)
  - `@PutMapping("/{id}")` - PUT /api/tasks/{id} (update)
  - `@DeleteMapping("/{id}")` - DELETE /api/tasks/{id} (delete)
  - CORS enabled with `@CrossOrigin(origins = "*")`

#### Configuration
- **`CorsConfig.java`** - CORS configuration allowing frontend communication
  - Allows all origins (*)
  - Allows all HTTP methods (GET, POST, PUT, DELETE, OPTIONS)
  - Enables cross-origin requests

### Frontend Files

#### Core Files
- **`index.html`** - HTML entry point with app div for Vue mounting
- **`package.json`** - NPM configuration with Vue 3, Pinia, Axios dependencies
- **`vite.config.js`** - Vite build tool configuration with API proxy
- **`main.js`** - Vue app initialization with Pinia and Router

#### Application Component
- **`App.vue`** - Root Vue component with global styles and router-view

#### Router Configuration
- **`router/index.js`** - Vue Router setup with routes:
  - `/` - TaskList page
  - `/new` - Create new task
  - `/edit/:id` - Edit task

#### State Management
- **`stores/taskStore.js`** - Pinia store with:
  - State: tasks, loading, error
  - Computed: tasksByStatus (count by status)
  - Actions: fetchTasks, getTaskById, createTask, updateTask, deleteTask
  - API integration using axios

#### Services
- **`services/api.js`** - Axios API client configuration
  - Base URL: `http://localhost:8080/api`
  - Request/response interceptors for logging and error handling
  - Methods: getAllTasks, getTask, createTask, updateTask, deleteTask

#### View Components
- **`views/TaskList.vue`** - Task list and dashboard page
  - Displays all tasks with filtering by status
  - Statistics showing count of tasks by status
  - Edit and Delete buttons for each task
  - Create new task button (router link)
  - Task cards with status color-coding
  - Responsive design

- **`views/TaskForm.vue`** - Create/Edit task form
  - Title field (required, minimum 3 characters)
  - Description field (optional, textarea)
  - Status dropdown (TODO, IN_PROGRESS, DONE)
  - Form validation with error messages
  - Submit button (Create or Update based on mode)
  - Cancel button to return to list

## Architecture Layers

### Backend Architecture (Spring Boot Layered Architecture)

```
HTTP Request
    ↓
┌─────────────────────────────┐
│   Controller Layer          │  (TaskController)
│   - REST endpoints          │
│   - Request handling        │
│   - CORS support            │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   Service Layer             │  (TaskService)
│   - Business logic          │
│   - Validation              │
│   - Transactions            │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   Repository Layer          │  (TaskRepository)
│   - Data access             │
│   - JPA queries             │
│   - Database operations     │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   Entity Layer              │  (Task Entity)
│   - Database mapping        │
│   - Data models             │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   Database                  │  (H2 In-Memory)
│   - Data persistence        │
└─────────────────────────────┘
```

### Frontend Architecture (Vue 3 Composition API)

```
Browser
    ↓
┌─────────────────────────────┐
│   App.vue                   │  (Root component)
│   - Router outlet           │
│   - Global styles           │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   Vue Router                │  (router/index.js)
│   - Route management        │
│   - Component navigation    │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   Views                     │  (TaskList, TaskForm)
│   - Page components         │
│   - Form handling           │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   Pinia Store               │  (taskStore.js)
│   - State management        │
│   - Actions (API calls)     │
│   - Computed properties     │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   API Service               │  (services/api.js)
│   - Axios client            │
│   - Interceptors            │
│   - Request/Response        │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   HTTP Client               │  (Axios)
│   - REST API calls          │
└──────────────┬──────────────┘
               ↓
┌─────────────────────────────┐
│   Backend API               │  (Spring Boot)
│   - Port 8080               │
│   - /api/tasks endpoints    │
└─────────────────────────────┘
```

## Key Dependencies

### Backend
- **spring-boot-starter-web**: REST API support
- **spring-boot-starter-data-jpa**: ORM and database access
- **h2**: In-memory database
- **lombok**: Code generation (getters, setters, constructors)
- **spring-boot-devtools**: Live reload

### Frontend
- **vue**: Vue 3 framework
- **pinia**: State management
- **axios**: HTTP client
- **vite**: Build tool and dev server
- **@vitejs/plugin-vue**: Vite Vue support

## API Response Examples

### Get All Tasks
```json
[
  {
    "id": 1,
    "title": "Learn Spring Boot",
    "description": "Study Spring Boot fundamentals",
    "status": "IN_PROGRESS",
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T14:45:00"
  },
  {
    "id": 2,
    "title": "Build Frontend",
    "description": null,
    "status": "TODO",
    "createdAt": "2024-01-15T11:00:00",
    "updatedAt": null
  }
]
```

### Create Task (Request)
```json
{
  "title": "Complete Assignment",
  "description": "Finish the full-stack project",
  "status": "TODO"
}
```

### Update Task Response
```json
{
  "id": 1,
  "title": "Learn Spring Boot",
  "description": "Study Spring Boot fundamentals",
  "status": "DONE",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": "2024-01-15T15:30:00"
}
```

## Configuration Details

### Spring Boot Configuration (application.properties)
- **Server Port**: 8080
- **Database**: H2 in-memory (`jdbc:h2:mem:taskdb`)
- **JPA DDL**: `create-drop` (creates and drops tables on startup)
- **H2 Console**: Enabled at `/h2-console`
- **SQL Logging**: Enabled for debugging

### Vite Configuration (vite.config.js)
- **Dev Port**: 5173
- **API Proxy**: `/api` routes to `http://localhost:8080`
- **Build Output**: `dist/` directory
- **Sourcemap**: Enabled for debugging

## Running the Application

### Prerequisites Installation
See `WINDOWS_SETUP.md` for Windows-specific instructions

### Quick Start (2 minutes)
See `QUICKSTART.md` for step-by-step instructions

### Detailed Documentation
See `README.md` for comprehensive documentation

## Development Workflow

1. **Start Backend**:
   ```bash
   cd backend && mvn spring-boot:run
   ```

2. **Start Frontend** (new terminal):
   ```bash
   cd frontend && npm install && npm run dev
   ```

3. **Open Browser**:
   - Application: `http://localhost:5173`
   - H2 Console: `http://localhost:8080/h2-console`
   - API: `http://localhost:8080/api/tasks`

4. **Development**:
   - Backend hot-reload via DevTools
   - Frontend hot-reload via Vite
   - Database resets on each backend restart
   - Check browser console for frontend errors
   - Check backend terminal for API errors

## Offline Functionality

✅ **Fully offline-capable after npm install**
- No external API calls required
- H2 database is in-memory
- All dependencies installed locally
- Perfect for exam environments

## Extensibility

The project structure allows for easy extensions:

### Adding New Features
- **New Entity**: Add new Java class in `backend/src/.../entity/`
- **New API Endpoint**: Add method in `TaskController.java`
- **New Business Logic**: Add method in `TaskService.java`
- **New Frontend Page**: Add Vue file in `frontend/src/views/`
- **New Store**: Add new store file in `frontend/src/stores/`

### Modifications
- Change database: Update `application.properties`
- Add more task fields: Update `Task.java` entity
- Customize UI: Modify Vue components
- Add validation: Update `TaskService.java` or Vue components

## Performance Considerations

- **H2 Database**: In-memory, fast for exam/development
- **Spring Boot 3.2.0**: Latest stable version with optimizations
- **Vue 3 Composition API**: Efficient reactivity system
- **Vite**: Fast build tool and dev server
- **Pinia**: Lightweight state management

## Code Quality

✅ **Best Practices Implemented**:
- Proper separation of concerns (MVC/MVVC architecture)
- RESTful API design
- CORS configuration for cross-origin requests
- Error handling and validation
- Code documentation and comments
- Responsive, clean UI design
- State management with Pinia
- API abstraction layer
- Form validation

## Support Resources

- **Vue 3 Docs**: https://vuejs.org/guide/
- **Spring Boot Docs**: https://spring.io/projects/spring-boot
- **Pinia Docs**: https://pinia.vuejs.org/
- **H2 Database**: http://www.h2database.com/

**This is a complete, production-ready full-stack application suitable for exam submissions!** 🎓



