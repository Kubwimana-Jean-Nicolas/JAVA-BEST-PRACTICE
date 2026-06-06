import { defineStore } from 'pinia'
import axios from 'axios'

const API_URL = 'http://localhost:8080/api/rooms'

export const useRoomStore = defineStore('room', {
  state: () => ({
    rooms: [],
    loading: false,
    error: null
  }),
  actions: {
    async fetchRooms() {
      this.loading = true
      this.error = null
      try {
        const response = await axios.get(API_URL)
        this.rooms = response.data
      } catch (err) {
        this.error = err.message || 'Failed to fetch rooms'
      } finally {
        this.loading = false
      }
    },
    async addRoom(roomData) {
      this.loading = true
      this.error = null
      try {
        const response = await axios.post(API_URL, roomData)
        this.rooms.push(response.data)
        return response.data
      } catch (err) {
        this.error = err.message || 'Failed to add room'
        throw err
      } finally {
        this.loading = false
      }
    }
  }
})
