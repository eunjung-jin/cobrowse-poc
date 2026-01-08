<script setup lang="ts">
import { ref, onMounted } from 'vue'
import { useConsultationStore } from '@/stores/consultation'

const consultationStore = useConsultationStore()
const isWidgetOpen = ref(false)
const sessionCode = ref('')

const toggleWidget = () => {
  isWidgetOpen.value = !isWidgetOpen.value
}

const startCobrowse = () => {
  if (window.CobrowseIO) {
    window.CobrowseIO.client().then((session: any) => {
      session.on('session.updated', () => {
        if (session.isActive()) {
          consultationStore.setCobrowseActive(true)
          sessionCode.value = session.code()
        }
      })
      session.on('session.ended', () => {
        consultationStore.setCobrowseActive(false)
        sessionCode.value = ''
      })
    })

    window.CobrowseIO.createSession().then((session: any) => {
      sessionCode.value = session.code()
    })
  } else {
    // Demo mode - Cobrowse SDK가 없을 때
    sessionCode.value = Math.random().toString(36).substring(2, 8).toUpperCase()
    consultationStore.setCobrowseActive(true)
  }
}

const endCobrowse = () => {
  if (window.CobrowseIO) {
    window.CobrowseIO.currentSession?.end()
  }
  consultationStore.setCobrowseActive(false)
  sessionCode.value = ''
}

onMounted(() => {
  // Cobrowse.io SDK 초기화 (실제 라이센스 키 필요)
  const script = document.createElement('script')
  script.src = 'https://js.cobrowse.io/CobrowseIO.js'
  script.async = true
  script.onload = () => {
    if (window.CobrowseIO) {
      window.CobrowseIO.license = 'YOUR_LICENSE_KEY'
      window.CobrowseIO.start()
    }
  }
  document.head.appendChild(script)
})
</script>

<template>
  <div class="cobrowse-widget">
    <!-- 플로팅 버튼 -->
    <button class="floating-btn" @click="toggleWidget" :class="{ active: consultationStore.isCobrowseActive }">
      <span v-if="!consultationStore.isCobrowseActive">상담</span>
      <span v-else class="active-indicator"></span>
    </button>

    <!-- 위젯 패널 -->
    <div class="widget-panel" v-show="isWidgetOpen">
      <div class="widget-header">
        <h3>원격 상담 서비스</h3>
        <button class="close-btn" @click="toggleWidget">&times;</button>
      </div>

      <div class="widget-content">
        <div v-if="!consultationStore.isCobrowseActive">
          <p class="widget-description">
            상담원과 화면을 공유하여<br>
            실시간으로 도움을 받으세요.
          </p>
          <ul class="feature-list">
            <li>실시간 화면 공유</li>
            <li>상담원 원격 안내</li>
            <li>보안 연결</li>
          </ul>
          <button class="btn btn-primary btn-block" @click="startCobrowse">
            화면 공유 시작
          </button>
          <router-link to="/consultation" class="consultation-link" @click="toggleWidget">
            상담 신청하기 →
          </router-link>
        </div>

        <div v-else class="active-session">
          <div class="session-status">
            <span class="status-dot"></span>
            화면 공유 중
          </div>
          <div class="session-code">
            <span class="label">세션 코드</span>
            <span class="code">{{ sessionCode }}</span>
          </div>
          <p class="session-info">
            상담원에게 위 코드를 알려주세요.
          </p>
          <button class="btn btn-outline btn-block" @click="endCobrowse">
            화면 공유 종료
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.cobrowse-widget {
  position: fixed;
  bottom: 24px;
  right: 24px;
  z-index: 1000;
}

.floating-btn {
  width: 60px;
  height: 60px;
  border-radius: 50%;
  background: linear-gradient(135deg, #0066cc, #004999);
  color: white;
  border: none;
  font-size: 14px;
  font-weight: 600;
  box-shadow: 0 4px 16px rgba(0, 102, 204, 0.4);
  transition: all 0.3s;
}

.floating-btn:hover {
  transform: scale(1.05);
  box-shadow: 0 6px 20px rgba(0, 102, 204, 0.5);
}

.floating-btn.active {
  background: linear-gradient(135deg, #00a86b, #008855);
  box-shadow: 0 4px 16px rgba(0, 168, 107, 0.4);
}

.active-indicator {
  display: inline-block;
  width: 12px;
  height: 12px;
  background-color: white;
  border-radius: 50%;
  animation: pulse 1.5s infinite;
}

@keyframes pulse {
  0%, 100% { opacity: 1; }
  50% { opacity: 0.5; }
}

.widget-panel {
  position: absolute;
  bottom: 70px;
  right: 0;
  width: 320px;
  background: white;
  border-radius: 16px;
  box-shadow: 0 8px 32px rgba(0, 0, 0, 0.15);
  overflow: hidden;
}

.widget-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 16px 20px;
  background: linear-gradient(135deg, #0066cc, #004999);
  color: white;
}

.widget-header h3 {
  font-size: 16px;
  font-weight: 600;
}

.close-btn {
  background: none;
  border: none;
  color: white;
  font-size: 24px;
  cursor: pointer;
}

.widget-content {
  padding: 24px 20px;
}

.widget-description {
  font-size: 15px;
  color: var(--text-color);
  line-height: 1.6;
  margin-bottom: 16px;
}

.feature-list {
  list-style: none;
  margin-bottom: 20px;
}

.feature-list li {
  padding: 8px 0;
  padding-left: 24px;
  position: relative;
  font-size: 14px;
  color: var(--text-light);
}

.feature-list li::before {
  content: '✓';
  position: absolute;
  left: 0;
  color: var(--success-color);
  font-weight: bold;
}

.btn-block {
  width: 100%;
}

.consultation-link {
  display: block;
  text-align: center;
  margin-top: 16px;
  color: var(--primary-color);
  font-size: 14px;
}

.active-session {
  text-align: center;
}

.session-status {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  font-size: 16px;
  font-weight: 600;
  color: var(--success-color);
  margin-bottom: 20px;
}

.status-dot {
  width: 10px;
  height: 10px;
  background-color: var(--success-color);
  border-radius: 50%;
  animation: pulse 1.5s infinite;
}

.session-code {
  background-color: var(--bg-light);
  padding: 16px;
  border-radius: 8px;
  margin-bottom: 16px;
}

.session-code .label {
  display: block;
  font-size: 12px;
  color: var(--text-light);
  margin-bottom: 8px;
}

.session-code .code {
  font-size: 28px;
  font-weight: 700;
  letter-spacing: 4px;
  color: var(--primary-color);
}

.session-info {
  font-size: 13px;
  color: var(--text-light);
  margin-bottom: 20px;
}
</style>
