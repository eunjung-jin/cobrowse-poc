import { createRouter, createWebHistory } from 'vue-router'
import Home from '@/views/Home.vue'
import Products from '@/views/Products.vue'
import ProductDetail from '@/views/ProductDetail.vue'
import Apply from '@/views/Apply.vue'
import Consultation from '@/views/Consultation.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    {
      path: '/',
      name: 'home',
      component: Home
    },
    {
      path: '/products',
      name: 'products',
      component: Products
    },
    {
      path: '/products/:id',
      name: 'product-detail',
      component: ProductDetail
    },
    {
      path: '/apply/:id',
      name: 'apply',
      component: Apply
    },
    {
      path: '/consultation',
      name: 'consultation',
      component: Consultation
    }
  ]
})

export default router
