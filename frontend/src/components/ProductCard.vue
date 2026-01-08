<script setup lang="ts">
import { computed } from 'vue'
import { RouterLink } from 'vue-router'
import type { InsuranceProduct } from '@/types'

const props = defineProps<{
  product: InsuranceProduct
}>()

const features = computed(() => {
  return props.product.features?.split(',') || []
})

const formatPrice = (price: number) => {
  return price.toLocaleString('ko-KR')
}
</script>

<template>
  <div class="product-card card">
    <div class="card-header">
      <span class="badge badge-category">{{ product.category }}</span>
      <span v-if="product.isPopular" class="badge badge-popular">인기</span>
    </div>

    <h3 class="product-name">{{ product.name }}</h3>
    <p class="product-description">{{ product.description }}</p>

    <div class="product-features">
      <span v-for="feature in features.slice(0, 3)" :key="feature" class="feature-tag">
        {{ feature }}
      </span>
    </div>

    <div class="product-price">
      <span class="price-label">월 보험료</span>
      <span class="price-value">{{ formatPrice(product.monthlyPremium) }}원~</span>
    </div>

    <div class="product-coverage">
      <span class="coverage-label">보장금액</span>
      <span class="coverage-value">{{ product.coverageAmount }}</span>
    </div>

    <div class="card-actions">
      <RouterLink :to="`/products/${product.id}`" class="btn btn-outline">
        자세히 보기
      </RouterLink>
      <RouterLink :to="`/apply/${product.id}`" class="btn btn-primary">
        가입하기
      </RouterLink>
    </div>
  </div>
</template>

<style scoped>
.product-card {
  display: flex;
  flex-direction: column;
  height: 100%;
}

.card-header {
  display: flex;
  gap: 8px;
  margin-bottom: 16px;
}

.product-name {
  font-size: 20px;
  font-weight: 700;
  color: var(--text-color);
  margin-bottom: 12px;
}

.product-description {
  font-size: 14px;
  color: var(--text-light);
  line-height: 1.6;
  margin-bottom: 16px;
  flex-grow: 1;
}

.product-features {
  display: flex;
  flex-wrap: wrap;
  gap: 8px;
  margin-bottom: 20px;
}

.feature-tag {
  padding: 4px 8px;
  background-color: var(--bg-light);
  border-radius: 4px;
  font-size: 12px;
  color: var(--text-light);
}

.product-price,
.product-coverage {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 0;
  border-top: 1px solid var(--border-color);
}

.price-label,
.coverage-label {
  font-size: 14px;
  color: var(--text-light);
}

.price-value {
  font-size: 20px;
  font-weight: 700;
  color: var(--primary-color);
}

.coverage-value {
  font-size: 16px;
  font-weight: 600;
  color: var(--text-color);
}

.card-actions {
  display: flex;
  gap: 12px;
  margin-top: 20px;
}

.card-actions .btn {
  flex: 1;
  padding: 12px;
  font-size: 14px;
}
</style>
