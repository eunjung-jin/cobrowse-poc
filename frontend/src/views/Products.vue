<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useProductStore } from '@/stores/product'
import ProductCard from '@/components/ProductCard.vue'

const productStore = useProductStore()
const selectedCategory = ref('전체')

const categories = ['전체', '생명보험', '건강보험', '저축보험', '운전자보험', '어린이보험', '연금보험']

const filteredProducts = computed(() => {
  if (selectedCategory.value === '전체') {
    return productStore.products
  }
  return productStore.products.filter(p => p.category === selectedCategory.value)
})

onMounted(() => {
  productStore.fetchProducts()
})
</script>

<template>
  <div class="products-page">
    <section class="page-header">
      <div class="container">
        <h1>보험상품</h1>
        <p>삼성생명 다이렉트의 다양한 보험상품을 만나보세요.</p>
      </div>
    </section>

    <section class="products-content">
      <div class="container">
        <!-- 카테고리 필터 -->
        <div class="category-filter">
          <button
            v-for="category in categories"
            :key="category"
            :class="['filter-btn', { active: selectedCategory === category }]"
            @click="selectedCategory = category"
          >
            {{ category }}
          </button>
        </div>

        <!-- 상품 목록 -->
        <div v-if="productStore.isLoading" class="loading">
          상품을 불러오는 중...
        </div>
        <div v-else-if="filteredProducts.length === 0" class="no-products">
          해당 카테고리에 상품이 없습니다.
        </div>
        <div v-else class="product-grid">
          <ProductCard
            v-for="product in filteredProducts"
            :key="product.id"
            :product="product"
          />
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.page-header {
  background: linear-gradient(135deg, #0066cc 0%, #004999 100%);
  color: white;
  padding: 60px 0;
  text-align: center;
}

.page-header h1 {
  font-size: 36px;
  font-weight: 700;
  margin-bottom: 12px;
}

.page-header p {
  font-size: 18px;
  opacity: 0.9;
}

.products-content {
  padding: 40px 0 80px;
}

.category-filter {
  display: flex;
  flex-wrap: wrap;
  gap: 12px;
  margin-bottom: 40px;
  justify-content: center;
}

.filter-btn {
  padding: 10px 20px;
  border: 1px solid var(--border-color);
  border-radius: 24px;
  background: white;
  font-size: 14px;
  font-weight: 500;
  color: var(--text-color);
  transition: all 0.2s;
}

.filter-btn:hover {
  border-color: var(--primary-color);
  color: var(--primary-color);
}

.filter-btn.active {
  background-color: var(--primary-color);
  border-color: var(--primary-color);
  color: white;
}

.product-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 24px;
}

.loading,
.no-products {
  text-align: center;
  padding: 60px;
  color: var(--text-light);
  font-size: 16px;
}
</style>
