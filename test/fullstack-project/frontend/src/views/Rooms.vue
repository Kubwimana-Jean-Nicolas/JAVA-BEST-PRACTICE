<template>
  <div class="container mx-auto p-4">
    <nav class="mb-8 flex justify-start">
      <router-link 
        to="/bookings" 
        class="bg-blue-600 text-white px-4 py-2 rounded shadow hover:bg-blue-700 transition"
        aria-label="Go to Booking Page"
      >
        Go to Bookings
      </router-link>
    </nav>

    <h1 class="text-3xl font-bold mb-6">Study Rooms</h1>

    <!-- Add Room Form -->
    <section class="bg-white p-6 rounded-lg shadow-md mb-8" aria-labelledby="add-room-title">
      <h2 id="add-room-title" class="text-xl font-semibold mb-4">Add New Room</h2>
      <form @submit.prevent="handleSubmit" class="grid grid-cols-1 md:grid-cols-3 gap-4">
        <div>
          <label for="name" class="block text-sm font-medium text-gray-700">Room Name</label>
          <input 
            type="text" 
            id="name" 
            v-model="newRoom.name" 
            required 
            class="mt-1 block w-full border border-gray-300 rounded-md shadow-sm p-2 focus:ring-blue-500 focus:border-blue-500"
          >
        </div>
        <div>
          <label for="capacity" class="block text-sm font-medium text-gray-700">Capacity</label>
          <input 
            type="number" 
            id="capacity" 
            v-model.number="newRoom.capacity" 
            required 
            class="mt-1 block w-full border border-gray-300 rounded-md shadow-sm p-2 focus:ring-blue-500 focus:border-blue-500"
          >
        </div>
        <div>
          <label for="location" class="block text-sm font-medium text-gray-700">Location</label>
          <input 
            type="text" 
            id="location" 
            v-model="newRoom.location" 
            required 
            class="mt-1 block w-full border border-gray-300 rounded-md shadow-sm p-2 focus:ring-blue-500 focus:border-blue-500"
          >
        </div>
        <div class="md:col-span-3">
          <button 
            type="submit" 
            class="w-full bg-green-600 text-white px-4 py-2 rounded shadow hover:bg-green-700 transition focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-green-500"
            :disabled="roomStore.loading"
          >
            {{ roomStore.loading ? 'Adding...' : 'Add Room' }}
          </button>
        </div>
      </form>
    </section>

    <!-- Rooms List -->
    <section aria-labelledby="rooms-list-title">
      <h2 id="rooms-list-title" class="text-xl font-semibold mb-4">Available Rooms</h2>
      <div v-if="roomStore.loading && !roomStore.rooms.length" class="text-center py-4">Loading rooms...</div>
      <div v-else-if="roomStore.error" class="bg-red-100 border border-red-400 text-red-700 px-4 py-3 rounded mb-4 shadow-sm" role="alert">
        {{ roomStore.error }}
      </div>
      <div v-else class="overflow-x-auto">
        <table class="min-w-full bg-white border border-gray-200 shadow-sm rounded-lg" aria-describedby="rooms-list-title">
          <thead class="bg-gray-50">
            <tr>
              <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Name</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Capacity</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Location</th>
              <th scope="col" class="px-6 py-3 text-left text-xs font-medium text-gray-500 uppercase tracking-wider">Availability</th>
            </tr>
          </thead>
          <tbody class="divide-y divide-gray-200">
            <tr v-for="room in roomStore.rooms" :key="room.id">
              <td class="px-6 py-4 whitespace-nowrap">{{ room.name }}</td>
              <td class="px-6 py-4 whitespace-nowrap">{{ room.capacity }}</td>
              <td class="px-6 py-4 whitespace-nowrap">{{ room.location }}</td>
              <td class="px-6 py-4 whitespace-nowrap">
                <span 
                  :class="[
                    'px-2 inline-flex text-xs leading-5 font-semibold rounded-full',
                    isRoomAvailable(room.id) ? 'bg-green-100 text-green-800' : 'bg-red-100 text-red-800'
                  ]"
                >
                  {{ isRoomAvailable(room.id) ? 'Available' : 'Occupied' }}
                </span>
              </td>
            </tr>
            <tr v-if="!roomStore.rooms.length">
              <td colspan="4" class="px-6 py-4 text-center text-gray-500">No rooms found.</td>
            </tr>
          </tbody>
        </table>
      </div>
    </section>
  </div>
</template>

<script>
import { useRoomStore } from '../stores/roomStore'
import { useBookingStore } from '../stores/bookingStore'
import { onMounted, reactive } from 'vue'

export default {
  name: 'Rooms',
  setup() {
    const roomStore = useRoomStore()
    const bookingStore = useBookingStore()
    const newRoom = reactive({
      name: '',
      capacity: 0,
      location: ''
    })

    onMounted(async () => {
      await Promise.all([
        roomStore.fetchRooms(),
        bookingStore.fetchBookings()
      ])
    })

    const handleSubmit = async () => {
      try {
        await roomStore.addRoom({ ...newRoom })
        newRoom.name = ''
        newRoom.capacity = 0
        newRoom.location = ''
      } catch (err) {
        console.error('Failed to add room:', err)
      }
    }

    const isRoomAvailable = (roomId) => {
      // A room is NOT available if there is at least one booking for it that is NOT released
      const activeBooking = bookingStore.bookings.find(
        b => b.room && b.room.id === roomId && !b.released
      )
      return !activeBooking
    }

    return {
      roomStore,
      bookingStore,
      newRoom,
      handleSubmit,
      isRoomAvailable
    }
  }
}
</script>
