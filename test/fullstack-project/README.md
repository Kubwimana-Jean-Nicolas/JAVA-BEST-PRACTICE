# Study Room Booking System

A full-stack application for managing study room availability and student bookings.

## Tech Stack

- **Backend**: Spring Boot 3.2.0 (Java 17)
- **Frontend**: Vue 3 (Composition API)
- **State Management**: Pinia
- **Styling**: Tailwind CSS
- **Database**: H2 File-based Database
- **Build Tools**: Maven (Backend), Vite (Frontend)

## Features

### Room Management
- View all study rooms with details: Name, Capacity, Location, and Real-time Availability.
- Add new rooms with an easy-to-use form.
- Automatic availability calculation based on active bookings.

### Booking Management
- Create new bookings for students (Student Name, ID, Room, and Time Slot).
- View a comprehensive list of all current bookings.
- **Cancel Booking**: Permanently remove a booking from the system.
- **Release Booking**: Mark a booking as completed, freeing up the room for others.

### UX & Accessibility
- **WCAG Compliant**: Built with semantic HTML and ARIA labels.
- **Keyboard Navigation**: Full support for tab-based navigation.
- **Responsive Design**: Modern UI powered by Tailwind CSS.
- **Navigation**: Quick-access buttons at the top-left to switch between Rooms and Bookings.

## REST API Endpoints

| Method    | Endpoint | Description |
|--------   |----------|-------------|

/**Rooms** 

| GET | `/api/rooms` | Get all rooms |
| POST | `/api/rooms` | Create a new room |
| **Bookings**| | |
| GET | `/api/bookings` | Get all bookings |
| POST | `/api/bookings` | Create a new booking |
| DELETE | `/api/bookings/{id}` | Cancel/Delete a booking |
| PUT | `/api/booking/release/{id}` | Release/Complete a booking |

## Installation & Setup

### Prerequisites
- Java 17 or higher
- Node.js 18+ and npm
- Maven 3.6+

### test the program

#### 1. Start the Backend
cd backend
mvn clean install -DskipTests
mvn spring-boot:run
```
The backend will be available at `http://localhost:8080`.
H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:file:./data/taskdb`)

#### 2. Start the Frontend
Open a **new** terminal in the root directory:
```bash
cd frontend
npm install
npm run dev
```
The frontend will be available at `http://localhost:5173`.

## Usage Guide
1. **Access the System**: Navigate to `http://localhost:5173`. You will land on the **Rooms** page.
2. **Add a Room**: Fill in the "Add New Room" form to populate the system.
3. **Make a Booking**: Click "Go to Bookings", select a room from the dropdown, and fill in the student details.
4. **Manage Bookings**: Use the "Cancel" or "Release" buttons in the booking list to manage room occupancy.
5. **Check Availability**: Return to the **Rooms** page to see real-time "Available" or "Occupied" statuses.
