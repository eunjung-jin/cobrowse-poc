<script setup lang="ts">
import { computed, onMounted } from 'vue'
import { useRoute, RouterLink } from 'vue-router'
import { useProductStore } from '@/stores/product'

const route = useRoute()
const productStore = useProductStore()

const productId = computed(() => Number(route.params.id))

const features = computed(() => {
  return productStore.currentProduct?.features?.split(',') || []
})

const formatPrice = (price: number) => {
  return price?.toLocaleString('ko-KR') || '0'
}

onMounted(() => {
  productStore.fetchProductById(productId.value)
})
</script>

<template>
  <div class="product-detail-page">
    <div class="container">
      <div v-if="productStore.isLoading" class="loading">
        상품 정보를 불러오는 중...
      </div>

      <div v-else-if="productStore.currentProduct" class="product-detail">
        <div class="breadcrumb">
          <RouterLink to="/">홈</RouterLink>
          <span>/</span>
          <RouterLink to="/products">보험상품</RouterLink>
          <span>/</span>
          <span>{{ productStore.currentProduct.name }}</span>
        </div>

        <div class="detail-content">
          <div class="detail-main">
            <div class="product-header">
              <span class="badge badge-category">{{ productStore.currentProduct.category }}</span>
              <span v-if="productStore.currentProduct.isPopular" class="badge badge-popular">인기상품</span>
            </div>

            <h1>{{ productStore.currentProduct.name }}</h1>
            <p class="description">{{ productStore.currentProduct.description }}</p>

            <div class="features-section">
              <h3>주요 보장내용</h3>
              <ul class="features-list">
                <li v-for="feature in features" :key="feature">
                  <span class="check-icon">✓</span>
                  {{ feature }}
                </li>
              </ul>
            </div>

            <div class="info-section">
              <h3>상품 안내</h3>
              <div class="info-grid">
                <div class="info-item">
                  <span class="label">가입 연령</span>
                  <span class="value">만 19세 ~ 65세</span>
                </div>
                <div class="info-item">
                  <span class="label">보험 기간</span>
                  <span class="value">10년 / 20년 / 30년</span>
                </div>
                <div class="info-item">
                  <span class="label">납입 주기</span>
                  <span class="value">월납 / 연납</span>
                </div>
                <div class="info-item">
                  <span class="label">보장 개시</span>
                  <span class="value">책임개시일로부터</span>
                </div>
              </div>
            </div>

            <div class="notice-section">
              <h3>유의사항</h3>
              <ul>
                <li>이 보험계약은 예금자보호법에 따라 예금보험공사가 보호하되, 보호한도는 본 보험회사에 있는 귀하의 모든 예금보호 대상 금융상품의 해약환급금(또는 만기 시 보험금이나 사고보험금)에 기타지급금을 합하여 1인당 "최고 5천만원"이며, 5천만원을 초과하는 나머지 금액은 보호하지 않습니다.</li>
                <li>보험계약 체결 전에 반드시 상품설명서 및 약관을 읽어보시기 바랍니다.</li>
              </ul>
            </div>
          </div>

          <div class="detail-sidebar">
            <div class="price-card card">
              <div class="price-info">
                <span class="price-label">월 보험료</span>
                <span class="price-value">{{ formatPrice(productStore.currentProduct.monthlyPremium) }}원~</span>
              </div>
              <div class="coverage-info">
                <span class="coverage-label">보장금액</span>
                <span class="coverage-value">{{ productStore.currentProduct.coverageAmount }}</span>
              </div>

              <RouterLink :to="`/apply/${productId}`" class="btn btn-primary btn-lg btn-block">
                온라인 가입하기
              </RouterLink>

              <div class="sidebar-links">
                <a href="#" class="link">보험료 계산하기</a>
                <a href="#" class="link">상품 약관 보기</a>
              </div>
            </div>

            <div class="consultation-card card">
              <h4>가입이 어려우신가요?</h4>
              <p>상담원과 화면을 공유하며<br>실시간으로 도움받으세요.</p>
              <RouterLink to="/consultation" class="btn btn-outline btn-block">
                상담 신청
              </RouterLink>
            </div>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.product-detail-page {
  padding: 40px 0 80px;
}

.loading {
  text-align: center;
  padding: 60px;
  color: var(--text-light);
}

.breadcrumb {
  display: flex;
  gap: 8px;
  font-size: 14px;
  color: var(--text-light);
  margin-bottom: 32px;
}

.breadcrumb a {
  color: var(--primary-color);
}

.breadcrumb a:hover {
  text-decoration: underline;
}

.detail-content {
  display: grid;
  grid-template-columns: 1fr 360px;
  gap: 40px;
}

.product-header {
  display: flex;
  gap: 8px;
  margin-bottom: 16px;
}

.detail-main h1 {
  font-size: 32px;
  font-weight: 700;
  color: var(--text-color);
  margin-bottom: 16px;
}

.description {
  font-size: 16px;
  color: var(--text-light);
  line-height: 1.8;
  margin-bottom: 40px;
}

.features-section,
.info-section,
.notice-section {
  margin-bottom: 40px;
}

.detail-main h3 {
  font-size: 20px;
  font-weight: 600;
  color: var(--text-color);
  margin-bottom: 20px;
  padding-bottom: 12px;
  border-bottom: 2px solid var(--primary-color);
}

.features-list {
  list-style: none;
}

.features-list li {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  font-size: 16px;
  border-bottom: 1px solid var(--border-color);
}

.check-icon {
  color: var(--success-color);
  font-weight: bold;
}

.info-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 16px;
}

.info-item {
  display: flex;
  justify-content: space-between;
  padding: 16px;
  background-color: var(--bg-light);
  border-radius: 8px;
}

.info-item .label {
  color: var(--text-light);
}

.info-item .value {
  font-weight: 500;
}

.notice-section ul {
  list-style: none;
}

.notice-section ul li {
  position: relative;
  padding-left: 16px;
  margin-bottom: 12px;
  font-size: 13px;
  color: var(--text-light);
  line-height: 1.6;
}

.notice-section ul li::before {
  content: '•';
  position: absolute;
  left: 0;
}

.detail-sidebar {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.price-card {
  position: sticky;
  top: 90px;
}

.price-info,
.coverage-info {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 0;
  border-bottom: 1px solid var(--border-color);
}

.price-label,
.coverage-label {
  font-size: 14px;
  color: var(--text-light);
}

.price-value {
  font-size: 28px;
  font-weight: 700;
  color: var(--primary-color);
}

.coverage-value {
  font-size: 18px;
  font-weight: 600;
}

.btn-block {
  width: 100%;
  margin-top: 24px;
}

.sidebar-links {
  display: flex;
  justify-content: center;
  gap: 24px;
  margin-top: 20px;
}

.sidebar-links .link {
  font-size: 14px;
  color: var(--primary-color);
}

.sidebar-links .link:hover {
  text-decoration: underline;
}

.consultation-card {
  text-align: center;
}

.consultation-card h4 {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 8px;
}

.consultation-card p {
  font-size: 14px;
  color: var(--text-light);
  margin-bottom: 16px;
}
</style>
