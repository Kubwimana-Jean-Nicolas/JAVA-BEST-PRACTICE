# Quick Start Guide

## Get Started in 2 Minutes

### Prerequisites
- Java 17+ installed
- Node.js 16+ installed
- Maven 3.6+ installed

### Terminal 1: Start Backend

```bash
cd fullstack-project/backend
mvn clean install
mvn spring-boot:run
```

Wait for: **"Started TaskManagementApplication"**

✅ Backend running on http://localhost:8080

### Terminal 2: Start Frontend

```bash
cd fullstack-project/frontend
npm install
npm run dev
```

✅ Frontend running on http://localhost:5173

### Open Application

🌐 **Visit**: http://localhost:5173

## Test the Application

1. **Create a Task**
   - Click "+ New Task"
   - Enter: "Learn Vue 3"
   - Click "Create Task"

2. **View Tasks**
   - See all tasks on home page
   - Check status counts

3. **Edit a Task**
   - Click "Edit" on any task
   - Change status to "In Progress"
   - Click "Update Task"

4. **Delete a Task**
   - Click "Delete"
   - Confirm deletion

## Features Working?

- ✅ Create Task
- ✅ View All Tasks
- ✅ Update Task Status/Details
- ✅ Delete Task
- ✅ Task Statistics
- ✅ Form Validation
- ✅ Error Handling

## Verify Backend API (Optional)

In another terminal:

```bash
# Get all tasks
curl http://localhost:8080/api/tasks

# Create task
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"Test","status":"TODO"}'
```

## Access H2 Database Console

Visit: http://localhost:8080/h2-console
- URL: `jdbc:h2:mem:taskdb`
- User: `sa`
- Password: (leave empty)

## Common Issues

| Issue | Solution |
|-------|----------|
| Port 8080 in use | Edit `backend/src/main/resources/application.properties` |
| npm install fails | Delete `package-lock.json`, try again |
| Frontend can't reach API | Ensure backend is running on port 8080 |
| Java version error | Install Java 17+: `java -version` |

## Stop Applications

- **Backend**: Press `Ctrl+C` in Terminal 1
- **Frontend**: Press `Ctrl+C` in Terminal 2

## Next Steps

- Modify UI in `/frontend/src/views/`
- Add business logic in `/backend/src/main/java/`
- Check API responses in browser DevTools Network tab
- View database in H2 Console

**Happy Coding! 🚀**
