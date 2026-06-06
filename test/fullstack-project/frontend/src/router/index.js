import { createRouter, createWebHistory } from 'vue-router'
import Rooms from '../views/Rooms.vue'
import Bookings from '../views/Bookings.vue'

const routes = [
  {
    path: '/',
    name: 'Rooms',
    component: Rooms
  },
  {
    path: '/bookings',
    name: 'Bookings',
    component: Bookings
  },
  {
    path: '/:pathMatch(.*)*',
    
    redirect: '/'
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router
