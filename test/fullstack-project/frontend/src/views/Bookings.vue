<template>
  <div class="container mx-auto p-4">
    <nav class="mb-8 flex justify-start">
      <router-link 
        to="/" 
        class="bg-blue-600 text-white px-4 py-2 rounded shadow hover:bg-blue-700 transition"
        aria-label="Go to Rooms Page"
      >
        Go to Rooms
      </router-link>
    </nav>

    <h1 class="text-3xl font-bold mb-6">Bookings</h1>

    <!-- Success/Error Messages -->
    <div v-if="bookingStore.successMessage" class="bg-green-100 border border-green-400 text-green-700 px-4 py-3 rounded mb-4 shadow-sm" role="alert">
      {{ bookingStore.successMessage }}
    </div>
    <div v-if="bookingStore.error" class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4 shadow-sm" role="alert">
      {{ bookingStore.error }}
    </div>

    <!-- Booking Form -->
    <section class="bg-white p-6 rounded-lg shadow-md mb-8" aria-labelledby="booking-form-title">
      <h2 id="booking-form-title" class="text-xl font-semibold mb-4">Create New Booking</h2>
      <form @submit.prevent="handleSubmit" class="grid grid-cols-1 md:grid-cols-2 gap-4">
        <div>
          <label for="studentName" class="block text-sm font-medium text-gray-700">Student Name</label>
          <input 
            type="text" 
            id="studentName" 
            v-model="newBooking.studentName" 
            required 
            class="mt-1 block w-full border border-gray-300 rounded-md shadow-sm p-2 focus:ring-blue-500 focus:border-blue-500"
          >
        </div>
        <div>
          <label for="studentId" class="block text-sm font-medium text-gray-700">Student ID</label>
          <input 
            type="text" 
            id="studentId" 
            v-model="newBooking.studentId" 
            required 
            class="mt-1 block w-full border border-gray-300 rounded-md shadow-sm p-2 focus:ring-blue-500 focus:border-blue-500"
          >
        </div>
        <div>
          <label for="roomId" class="block text-sm font-medium text-gray-700">Select Room</label>
          <select 
            id="roomId" 
            v-model="newBooking.roomId" 
            required 
            class="mt-1 block w-full border border-gray-300 rounded-md shadow-sm p-2 focus:ring-blue-500 focus:border-blue-500"
          >
            <option value="" disabled>Select a room</option>
            <option v-for="room in roomStore.rooms" :key="room.id" :value="room.id">
              {{ room.name }} ({{ room.location }})
            </option>
          </select>
        </div>
        <div class="grid grid-cols-2 gap-2">
          <div>
            <label for="bookingDate" class="block text-sm font-medium text-gray-700">Date</label>
            <input 
              type="date" 
              id="bookingDate" 
              v-model="newBooking.date" 
              required 
              class="mt-1 block w-full border border-gray-300 rounded-md shadow-sm p-2 focus:ring-blue-500 focus:border-blue-500"
            >
          </div>
          <div>
            <label for="timeSlot" class="block text-sm font-medium text-gray-700">Time Slot</label>
            <select 
              id="timeSlot" 
              v-model="newBooking.timeSlot" 
              required 
              class="mt-1 block w-full border border-gray-300 rounded-md shadow-sm p-2 focus:ring-blue-500 focus:border-blue-500"
            >
              <option value="" disabled>Select a slot</option>
              <option value="09:00 - 11:00">09:00 - 11:00</option>
              <option value="11:00 - 13:00">11:00 - 13:00</option>
              <option value="14:00 - 16:00">14:00 - 16:00</option>
              <option value="16:00 - 18:00">16:00 - 18:00</option>
            </select>
          </div>
        </div>
        <div class="md:col-span-2">
          <button 
            type="submit" 
            class="w-full bg-green-600 text-white px-4 py-2 rounded shadow hover:bg-green-700 transition focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500"
            :disabled="bookingStore.loading"
          >
            {{ bookingStore.loading ? 'Creating...' : 'Submit Booking' }}
          </button>
        </div>
      </form>
    </section>

    <!-- Booking List -->
    <section aria-labelledby="booking-list-title">
      <h2 id="booking-list-title" class="text-xl font-semibold mb-4">Current Bookings</h2>
      <div v-if="bookingStore.loading && !bookingStore.bookings.length" class="text-center py-4">Loading bookings...</div>
      <div v-else class="overflow-x-auto">
        <table class="min-w-full bg-white border border-gray-200 shadow-sm rounded-lg" aria-describedby="booking-list-title">
          <thead class="bg-gray-50">
            <tr>
              <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Student Name</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Room</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Date & Time</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Status</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Actions</th>
            </tr>
          </thead>
          <tbody class="divide-y divide-gray-200">
            <tr v-for="booking in bookingStore.bookings" :key="booking.id">
              <td class="px-6 py-4 whitespace-nowrap">{{ booking.studentName }}</td>
              <td class="px-6 py-4 whitespace-nowrap">{{ booking.room ? booking.room.name : 'N/A' }}</td>
              <td class="px-6 py-4 whitespace-nowrap">{{ booking.bookingDate }}</td>
              <td class="px-6 py-4 whitespace-nowrap">
                <span 
                  :class="[
                    'px-2 inline-flex text-xs leading-5 font-semibold rounded-full',
                    booking.released ? 'bg-green-100 text-green-800' : 'bg-yellow-100 text-yellow-800'
                  ]"
                >
                  {{ booking.released ? 'Released' : 'Active' }}
                </span>
              </td>
              <td class="px-6 py-4 whitespace-nowrap text-sm font-medium">
                <div class="flex space-x-3">
                  <button 
                    @click="handleCancel(booking.id)" 
                    class="text-red-600 hover:text-red-900 focus:outline-none focus:underline"
                    aria-label="Cancel booking"
                  >
                    Cancel
                  </button>
                  <button 
                    v-if="!booking.released"
                    @click="handleRelease(booking.id)" 
                    class="text-blue-600 hover:text-blue-900 focus:outline-none focus:underline"
                    aria-label="Release booking"
                  >
                    Release
                  </button>
                </div>
              </td>
            </tr>
            <tr v-if="!bookingStore.bookings.length">
              <td colspan="5" class="px-6 py-4 text-center text-gray-500">No bookings found.</td>
            </tr>
          </tbody>
        </table>
      </div>
    </section>
  </div>
</template>

<script>
import { useBookingStore } from '../stores/bookingStore'
import { useRoomStore } from '../stores/roomStore'
import { onMounted, reactive } from 'vue'

export default {
  name: 'Bookings',
  setup() {
    const bookingStore = useBookingStore()
    const roomStore = useRoomStore()

    const newBooking = reactive({
      studentName: '',
      studentId: '',
      roomId: '',
      date: '',
      timeSlot: ''
    })

    onMounted(() => {
      bookingStore.fetchBookings()
      roomStore.fetchRooms()
    })

    const handleSubmit = async () => {
      const bookingData = {
        studentName: newBooking.studentName,
        studentId: newBooking.studentId,
        room: { id: newBooking.roomId },
        bookingDate: `${newBooking.date} ${newBooking.timeSlot}`
      }

      try {
        await bookingStore.createBooking(bookingData)
        // Reset form
        newBooking.studentName = ''
        newBooking.studentId = ''
        newBooking.roomId = ''
        newBooking.date = ''
        newBooking.timeSlot = ''
      } catch (err) {
        console.error('Failed to create booking:', err)
      }
    }

    const handleCancel = async (id) => {
      if (confirm('Are you sure you want to cancel this booking?')) {
        try {
          await bookingStore.deleteBooking(id)
        } catch (err) {
          console.error('Failed to cancel booking:', err)
        }
      }
    }

    const handleRelease = async (id) => {
      try {
        await bookingStore.releaseBooking(id)
      } catch (err) {
        console.error('Failed to release booking:', err)
      }
    }

    return {
      bookingStore,
      roomStore,
      newBooking,
      handleSubmit,
      handleCancel,
      handleRelease
    }
  }
}
</script>
