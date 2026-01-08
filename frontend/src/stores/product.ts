import { defineStore } from 'pinia'
import { ref } from 'vue'
import type { InsuranceProduct } from '@/types'
import { productApi } from '@/api'

export const useProductStore = defineStore('product', () => {
  const products = ref<InsuranceProduct[]>([])
  const popularProducts = ref<InsuranceProduct[]>([])
  const currentProduct = ref<InsuranceProduct | null>(null)
  const isLoading = ref(false)

  async function fetchProducts() {
    isLoading.value = true
    try {
      const { data } = await productApi.getAll()
      products.value = data
    } finally {
      isLoading.value = false
    }
  }

  async function fetchPopularProducts() {
    isLoading.value = true
    try {
      const { data } = await productApi.getPopular()
      popularProducts.value = data
    } finally {
      isLoading.value = false
    }
  }

  async function fetchProductById(id: number) {
    isLoading.value = true
    try {
      const { data } = await productApi.getById(id)
      currentProduct.value = data
    } finally {
      isLoading.value = false
    }
  }

  return {
    products,
    popularProducts,
    currentProduct,
    isLoading,
    fetchProducts,
    fetchPopularProducts,
    fetchProductById
  }
})
