# Testing Guide & API Verification

## Testing Checklist

### ✅ Backend Testing

#### 1. Backend Startup
- [ ] Navigate to backend folder
- [ ] Run `mvn clean install`
- [ ] Run `mvn spring-boot:run`
- [ ] Verify: "Started TaskManagementApplication in X seconds"
- [ ] Application accessible at `http://localhost:8080`

#### 2. H2 Database Console
- [ ] Open `http://localhost:8080/h2-console`
- [ ] Driver Class: `org.h2.Driver`
- [ ] JDBC URL: `jdbc:h2:mem:taskdb`
- [ ] User Name: `sa`
- [ ] Password: (empty)
- [ ] Click "Connect"
- [ ] Verify: "tasks" table visible
- [ ] Table has columns: ID, TITLE, DESCRIPTION, STATUS, CREATED_AT, UPDATED_AT

#### 3. REST API Endpoints (using curl or Postman)

**Test 1: Create Task**
```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Test Task 1",
    "description": "This is a test task",
    "status": "TODO"
  }'
```
Expected: HTTP 201, returns task with ID

**Test 2: Get All Tasks**
```bash
curl http://localhost:8080/api/tasks
```
Expected: HTTP 200, returns JSON array of tasks

**Test 3: Get Single Task**
```bash
curl http://localhost:8080/api/tasks/1
```
Expected: HTTP 200, returns task object

**Test 4: Update Task**
```bash
curl -X PUT http://localhost:8080/api/tasks/1 \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Updated Task",
    "status": "IN_PROGRESS"
  }'
```
Expected: HTTP 200, returns updated task

**Test 5: Delete Task**
```bash
curl -X DELETE http://localhost:8080/api/tasks/1
```
Expected: HTTP 204 (No Content)

#### 4. Error Handling
- [ ] Create task with no title → HTTP 400 (Bad Request)
- [ ] Get task with invalid ID → HTTP 404 (Not Found)
- [ ] Delete non-existent task → HTTP 404 (Not Found)

### ✅ Frontend Testing

#### 1. Frontend Startup
- [ ] Navigate to frontend folder
- [ ] Run `npm install`
- [ ] Run `npm run dev`
- [ ] Verify: "Local: http://localhost:5173"
- [ ] Application loads in browser

#### 2. Task List Page (Home)
- [ ] Page loads successfully
- [ ] Title displays "Task Management System"
- [ ] "+ New Task" button visible
- [ ] Task statistics display (To Do: 0, In Progress: 0, Done: 0)
- [ ] Empty state message shown if no tasks
- [ ] Fetches tasks from API on page load

#### 3. Create Task Feature
- [ ] Click "+ New Task" button
- [ ] Navigates to create form page
- [ ] Form has fields: Title, Description, Status
- [ ] Status dropdown shows: To Do, In Progress, Done
- [ ] Try submit with empty title → error message displayed
- [ ] Try submit with 1 character title → error message (min 3)
- [ ] Submit valid task → success, redirects to list
- [ ] New task appears in the list

#### 4. Task Display
- [ ] Tasks display in cards with all information
- [ ] Status badge shows correct color:
   - [ ] RED for TODO
   - [ ] YELLOW for IN_PROGRESS
   - [ ] GREEN for DONE
- [ ] Created date displays in readable format
- [ ] Description shows if provided
- [ ] Edit and Delete buttons visible for each task

#### 5. Edit Task Feature
- [ ] Click "Edit" on any task
- [ ] Form pre-fills with current task data
- [ ] Page title shows "Edit Task"
- [ ] Modify title, description, or status
- [ ] Click "Update Task"
- [ ] Returns to list with updated task
- [ ] Changes reflected in API

#### 6. Delete Task Feature
- [ ] Click "Delete" on any task
- [ ] Confirmation dialog appears
- [ ] Click Cancel → remains on list, task not deleted
- [ ] Click OK → task removed from list and database
- [ ] Statistics update correctly

#### 7. Statistics
- [ ] Statistics bar updates when tasks are added
- [ ] Statistics update when task status changed
- [ ] Count is accurate (TO DO + IN_PROGRESS + DONE = total)

#### 8. Error Handling
- [ ] If backend is down, error message displays
- [ ] "Retry" button appears on error
- [ ] Form validation works correctly
- [ ] API errors show user-friendly messages

### ✅ Integration Testing

#### 1. Frontend ↔ Backend Communication
- [ ] Frontend connects to backend successfully
- [ ] API calls use correct endpoints
- [ ] Request/response format is correct JSON
- [ ] CORS allows cross-origin requests
- [ ] No console errors in browser

#### 2. Full CRUD Workflow
1. [ ] Create 3 different tasks
2. [ ] View all tasks in list
3. [ ] Edit first task (change status to IN_PROGRESS)
4. [ ] View second task (unchanged, still TODO)
5. [ ] Update third task to DONE
6. [ ] Delete second task
7. [ ] Verify only tasks 1 and 3 remain
8. [ ] Statistics show: 0 TODO, 1 IN_PROGRESS, 1 DONE

#### 3. Data Persistence
- [ ] Refresh page → tasks still visible
- [ ] Data persists across page refreshes
- [ ] Each task has unique ID
- [ ] Created dates don't change on refresh

### ✅ Browser DevTools Testing

#### 1. Network Tab
- [ ] Monitor API calls in Network tab
- [ ] Verify correct HTTP methods are used
- [ ] Verify correct status codes (201, 200, 204, 404)
- [ ] Verify JSON payloads are correct
- [ ] No failed requests (404 or 500 errors)

#### 2. Console Tab
- [ ] No JavaScript errors
- [ ] No warning messages (except minor ones)
- [ ] API request logs visible
- [ ] API response logs visible

#### 3. Application/Storage Tab (if needed)
- [ ] No errors in LocalStorage (if used)
- [ ] SessionStorage clean

## Manual Test Cases

### Test Case 1: Create Multiple Tasks
```
1. Create task: "Buy groceries"
   Status: TODO
   Description: "Milk, eggs, bread"
   
2. Create task: "Complete project"
   Status: TODO
   Description: (empty)
   
3. Create task: "Review code"
   Status: TODO
   Description: "Check pull requests"
```
Expected: All three tasks appear in list with correct data

### Test Case 2: Update Tasks
```
1. Click Edit on "Complete project"
2. Change status to "IN_PROGRESS"
3. Click Update Task
4. Verify status changed in list
5. Verify statistics updated (1 TODO, 1 IN_PROGRESS, 1 TODO)
```

### Test Case 3: Delete Task
```
1. Click Delete on "Buy groceries"
2. Click OK in confirmation
3. Task removed from list
4. Statistics updated: 1 TODO, 1 IN_PROGRESS, 1 TODO
5. Check H2 console - task gone from database
```

### Test Case 4: Offline Usage
```
1. Stop backend (Ctrl+C)
2. Try to create task in frontend
3. Error message displays
4. Verify error handling works correctly
5. Restart backend
6. Application recovers and functions normally
```

### Test Case 5: Browser Refresh
```
1. Create 5 tasks
2. Refresh browser (F5)
3. All 5 tasks still visible
4. Data persisted correctly
5. No duplicate IDs
```

## Performance Testing

### Load Testing
```
1. Create 100 tasks using automated script
2. Frontend should load list without lag
3. Page should remain responsive
4. Scrolling should be smooth
5. Statistics should update correctly
```

### Response Time Verification
- Create task: < 500ms
- Get all tasks: < 1000ms
- Update task: < 500ms
- Delete task: < 500ms

## Browser Compatibility

- [ ] Chrome/Chromium: Test
- [ ] Firefox: Test
- [ ] Edge: Test
- [ ] Safari: Test (if available)

All should work identically.

## Mobile/Responsive Testing

- [ ] Desktop (1920x1080): Verify layout
- [ ] Tablet (768x1024): Verify responsive
- [ ] Mobile (375x667): Verify responsive
- [ ] All UI elements accessible
- [ ] Forms readable and usable

## Accessibility Testing

- [ ] Tab navigation works
- [ ] Form labels associated with inputs
- [ ] Button colors have sufficient contrast
- [ ] Error messages clear and visible
- [ ] Focus indicators visible

## Final Verification Checklist

- [ ] Backend builds without errors
- [ ] Frontend installs without errors
- [ ] Both services start without errors
- [ ] All CRUD operations work
- [ ] No console errors
- [ ] No network errors
- [ ] Data persists across refreshes
- [ ] Offline handling works
- [ ] UI is clean and usable
- [ ] Code is well-organized
- [ ] Documentation is complete

## Debugging Tips

### Backend Issues
```bash
# Check if port 8080 is in use
netstat -ano | findstr :8080

# Check Java version
java -version

# Check Maven installation
mvn -version

# Build with verbose output
mvn clean install -X
```

### Frontend Issues
```bash
# Clear npm cache
npm cache clean --force

# Clear node_modules
rm -r node_modules package-lock.json
npm install

# Check Node version
node --version
npm --version

# Run dev server with verbose
npm run dev -- --debug
```

### API Issues
- Check browser DevTools Network tab
- Verify backend is running
- Check CORS headers in response
- Verify API URL is correct
- Check request method (POST vs PUT)
- Verify JSON format

### Database Issues
- Access H2 console at `http://localhost:8080/h2-console`
- Verify table structure
- Check for data in tables
- Look at query history for failed queries

## Test Report Template

```
Test Date: ___________
Tester: ___________
Backend Version: 1.0.0
Frontend Version: 1.0.0

PASSED: _____ tests
FAILED: _____ tests
SKIPPED: _____ tests

Issues Found:
1. _____________________
2. _____________________

Notes:
_____________________
```

## Continuous Testing

After every code change, verify:
- [ ] Backend compiles: `mvn clean install`
- [ ] No console errors in frontend
- [ ] All 5 CRUD operations work
- [ ] No API errors in browser Network tab
- [ ] UI displays correctly

**Happy Testing!** 🧪
