import { defineStore } from 'pinia'
import axios from 'axios'

const API_URL = 'http://localhost:8080/api/bookings'

export const useBookingStore = defineStore('booking', {
  state: () => ({
    bookings: [],
    loading: false,
    error: null,
    successMessage: null
  }),
  actions: {
    async fetchBookings() {
      this.loading = true
      this.error = null
      try {
        const response = await axios.get(API_URL)
        this.bookings = response.data
      } catch (err) {
        this.error = err.message || 'Failed to fetch bookings'
      } finally {
        this.loading = false
      }
    },
    async createBooking(bookingData) {
      this.loading = true
      this.error = null
      this.successMessage = null
      try {
        const response = await axios.post(API_URL, bookingData)
        this.bookings.push(response.data)
        this.successMessage = 'Booking created successfully!'
        return response.data
      } catch (err) {
        this.error = err.message || 'Failed to create booking'
        throw err
      } finally {
        this.loading = false
      }
    },
    async deleteBooking(id) {
      this.loading = true
      this.error = null
      try {
        await axios.delete(`${API_URL}/${id}`)
        this.bookings = this.bookings.filter(b => b.id !== id)
      } catch (err) {
        this.error = err.message || 'Failed to delete booking'
        throw err
      } finally {
        this.loading = false
      }
    },
    async releaseBooking(id) {
      this.loading = true
      this.error = null
      try {
        const response = await axios.put(`${API_URL}/release/${id}`)
        const index = this.bookings.findIndex(b => b.id === id)
        if (index !== -1) {
          this.bookings[index] = response.data
        }
      } catch (err) {
        this.error = err.message || 'Failed to release booking'
        throw err
      } finally {
        this.loading = false
      }
    }
  }
})
