<script setup lang="ts">
import { RouterLink } from 'vue-router'
</script>

<template>
  <header class="header">
    <div class="container header-content">
      <RouterLink to="/" class="logo">
        <div class="logo-text">
          <span class="logo-main">삼성생명</span>
          <span class="logo-sub">다이렉트</span>
        </div>
      </RouterLink>

      <nav class="nav">
        <RouterLink to="/products" class="nav-link">보험상품</RouterLink>
        <RouterLink to="/consultation" class="nav-link">상담신청</RouterLink>
      </nav>

      <div class="header-actions">
        <button class="btn btn-outline btn-sm">로그인</button>
      </div>
    </div>
  </header>
</template>

<style scoped>
.header {
  background-color: white;
  box-shadow: 0 2px 4px rgba(0, 0, 0, 0.08);
  position: sticky;
  top: 0;
  z-index: 100;
}

.header-content {
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 70px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 8px;
}

.logo-text {
  display: flex;
  flex-direction: column;
}

.logo-main {
  font-size: 20px;
  font-weight: 700;
  color: #0066cc;
}

.logo-sub {
  font-size: 12px;
  color: #666;
}

.nav {
  display: flex;
  gap: 32px;
}

.nav-link {
  font-size: 16px;
  font-weight: 500;
  color: var(--text-color);
  transition: color 0.2s;
}

.nav-link:hover {
  color: var(--primary-color);
}

.nav-link.router-link-active {
  color: var(--primary-color);
}

.header-actions {
  display: flex;
  gap: 12px;
}

.btn-sm {
  padding: 8px 16px;
  font-size: 14px;
}
</style>
