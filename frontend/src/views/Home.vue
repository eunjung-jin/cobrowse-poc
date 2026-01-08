<script setup lang="ts">
import { onMounted } from 'vue'
import { RouterLink } from 'vue-router'
import { useProductStore } from '@/stores/product'
import ProductCard from '@/components/ProductCard.vue'

const productStore = useProductStore()

onMounted(() => {
  productStore.fetchPopularProducts()
})
</script>

<template>
  <div class="home">
    <!-- 히어로 섹션 -->
    <section class="hero">
      <div class="container hero-content">
        <div class="hero-text">
          <h1>인터넷으로 간편하게<br><span class="highlight">보험 가입</span>하세요</h1>
          <p class="hero-description">
            삼성생명 다이렉트에서 최대 30% 저렴한 보험료로<br>
            온라인 전용 보험상품을 만나보세요.
          </p>
          <div class="hero-actions">
            <RouterLink to="/products" class="btn btn-primary btn-lg">
              보험상품 보기
            </RouterLink>
            <RouterLink to="/consultation" class="btn btn-outline btn-lg">
              상담 신청
            </RouterLink>
          </div>
        </div>
        <div class="hero-visual">
          <div class="visual-card">
            <div class="icon">🛡️</div>
            <div class="text">
              <strong>100% 온라인</strong>
              <span>간편한 가입 절차</span>
            </div>
          </div>
          <div class="visual-card">
            <div class="icon">💰</div>
            <div class="text">
              <strong>최대 30% 할인</strong>
              <span>인터넷 전용 상품</span>
            </div>
          </div>
          <div class="visual-card">
            <div class="icon">📞</div>
            <div class="text">
              <strong>실시간 상담</strong>
              <span>화면 공유 지원</span>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- 인기 상품 섹션 -->
    <section class="popular-products">
      <div class="container">
        <h2 class="section-title">인기 보험상품</h2>
        <div v-if="productStore.isLoading" class="loading">로딩 중...</div>
        <div v-else class="product-grid">
          <ProductCard
            v-for="product in productStore.popularProducts"
            :key="product.id"
            :product="product"
          />
        </div>
        <div class="more-products">
          <RouterLink to="/products" class="btn btn-outline">
            전체 상품 보기 →
          </RouterLink>
        </div>
      </div>
    </section>

    <!-- 서비스 안내 섹션 -->
    <section class="service-info">
      <div class="container">
        <h2 class="section-title">왜 삼성생명 다이렉트인가요?</h2>
        <div class="info-grid">
          <div class="info-card">
            <div class="info-icon">💻</div>
            <h3>언제 어디서나</h3>
            <p>PC, 모바일에서 24시간<br>보험 가입이 가능합니다.</p>
          </div>
          <div class="info-card">
            <div class="info-icon">📋</div>
            <h3>간편한 가입</h3>
            <p>복잡한 서류 없이<br>5분 만에 가입 완료</p>
          </div>
          <div class="info-card">
            <div class="info-icon">🎧</div>
            <h3>전문 상담</h3>
            <p>화면 공유로 실시간<br>맞춤 상담을 받으세요</p>
          </div>
          <div class="info-card">
            <div class="info-icon">🔒</div>
            <h3>안전한 보안</h3>
            <p>개인정보 암호화로<br>안전하게 보호합니다</p>
          </div>
        </div>
      </div>
    </section>

    <!-- CTA 섹션 -->
    <section class="cta-section">
      <div class="container">
        <div class="cta-content">
          <h2>가입이 어려우신가요?</h2>
          <p>상담원과 화면을 공유하며 실시간으로 도움받으세요.</p>
          <RouterLink to="/consultation" class="btn btn-secondary btn-lg">
            상담 신청하기
          </RouterLink>
        </div>
      </div>
    </section>
  </div>
</template>

<style scoped>
.hero {
  background: linear-gradient(135deg, #0066cc 0%, #004999 100%);
  color: white;
  padding: 80px 0;
}

.hero-content {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 60px;
  align-items: center;
}

.hero-text h1 {
  font-size: 48px;
  font-weight: 700;
  line-height: 1.3;
  margin-bottom: 24px;
}

.hero-text .highlight {
  color: #ffd700;
}

.hero-description {
  font-size: 18px;
  opacity: 0.9;
  line-height: 1.8;
  margin-bottom: 32px;
}

.hero-actions {
  display: flex;
  gap: 16px;
}

.hero-actions .btn-outline {
  border-color: white;
  color: white;
}

.hero-actions .btn-outline:hover {
  background-color: white;
  color: var(--primary-color);
}

.hero-visual {
  display: flex;
  flex-direction: column;
  gap: 16px;
}

.visual-card {
  display: flex;
  align-items: center;
  gap: 16px;
  background: rgba(255, 255, 255, 0.15);
  backdrop-filter: blur(10px);
  padding: 20px 24px;
  border-radius: 12px;
}

.visual-card .icon {
  font-size: 32px;
}

.visual-card .text {
  display: flex;
  flex-direction: column;
}

.visual-card .text strong {
  font-size: 18px;
  font-weight: 600;
}

.visual-card .text span {
  font-size: 14px;
  opacity: 0.8;
}

.popular-products {
  padding: 80px 0;
}

.product-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
  gap: 24px;
}

.loading {
  text-align: center;
  padding: 40px;
  color: var(--text-light);
}

.more-products {
  text-align: center;
  margin-top: 40px;
}

.service-info {
  background-color: white;
  padding: 80px 0;
}

.info-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
}

.info-card {
  text-align: center;
  padding: 32px 24px;
}

.info-icon {
  font-size: 48px;
  margin-bottom: 16px;
}

.info-card h3 {
  font-size: 20px;
  font-weight: 600;
  margin-bottom: 12px;
  color: var(--text-color);
}

.info-card p {
  font-size: 14px;
  color: var(--text-light);
  line-height: 1.6;
}

.cta-section {
  background: linear-gradient(135deg, #ff6b00 0%, #e55f00 100%);
  padding: 60px 0;
}

.cta-content {
  text-align: center;
  color: white;
}

.cta-content h2 {
  font-size: 32px;
  font-weight: 700;
  margin-bottom: 12px;
}

.cta-content p {
  font-size: 18px;
  opacity: 0.9;
  margin-bottom: 24px;
}

.cta-content .btn-secondary {
  background-color: white;
  color: #ff6b00;
}

.cta-content .btn-secondary:hover {
  background-color: #f5f5f5;
}
</style>
