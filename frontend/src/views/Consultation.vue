<script setup lang="ts">
import { ref, computed } from 'vue'
import { useConsultationStore } from '@/stores/consultation'
import type { ConsultationRequest } from '@/types'

const consultationStore = useConsultationStore()

const formData = ref<ConsultationRequest>({
  customerName: '',
  phoneNumber: '',
  email: '',
  productCategory: '',
  inquiryContent: ''
})

const isSubmitted = ref(false)
const errors = ref<Record<string, string>>({})

const categories = [
  '생명보험',
  '건강보험',
  '저축보험',
  '운전자보험',
  '어린이보험',
  '연금보험',
  '기타 문의'
]

const validate = () => {
  errors.value = {}

  if (!formData.value.customerName.trim()) {
    errors.value.customerName = '이름을 입력해 주세요.'
  }

  if (!formData.value.phoneNumber.trim()) {
    errors.value.phoneNumber = '전화번호를 입력해 주세요.'
  } else if (!/^01[0-9]-?\d{3,4}-?\d{4}$/.test(formData.value.phoneNumber)) {
    errors.value.phoneNumber = '올바른 전화번호 형식이 아닙니다.'
  }

  if (!formData.value.productCategory) {
    errors.value.productCategory = '문의 유형을 선택해 주세요.'
  }

  return Object.keys(errors.value).length === 0
}

const submitForm = async () => {
  if (!validate()) return

  try {
    await consultationStore.createConsultation(formData.value)
    isSubmitted.value = true
  } catch (error) {
    alert('상담 신청 중 오류가 발생했습니다.')
  }
}

const startCobrowse = () => {
  if (window.CobrowseIO) {
    window.CobrowseIO.createSession()
  } else {
    consultationStore.setCobrowseActive(true)
  }
}
</script>

<template>
  <div class="consultation-page">
    <section class="page-header">
      <div class="container">
        <h1>상담 신청</h1>
        <p>보험 전문 상담원이 친절하게 안내해 드립니다.</p>
      </div>
    </section>

    <section class="consultation-content">
      <div class="container">
        <div class="content-grid">
          <!-- 상담 신청 폼 -->
          <div class="form-section" v-if="!isSubmitted">
            <div class="card">
              <h2>상담 신청서</h2>
              <p class="form-description">
                아래 정보를 입력해 주시면 상담원이 연락드립니다.
              </p>

              <form @submit.prevent="submitForm">
                <div class="form-group">
                  <label>이름 <span class="required">*</span></label>
                  <input
                    type="text"
                    v-model="formData.customerName"
                    placeholder="홍길동"
                    :class="{ error: errors.customerName }"
                  />
                  <span v-if="errors.customerName" class="error-message">{{ errors.customerName }}</span>
                </div>

                <div class="form-group">
                  <label>전화번호 <span class="required">*</span></label>
                  <input
                    type="tel"
                    v-model="formData.phoneNumber"
                    placeholder="010-1234-5678"
                    :class="{ error: errors.phoneNumber }"
                  />
                  <span v-if="errors.phoneNumber" class="error-message">{{ errors.phoneNumber }}</span>
                </div>

                <div class="form-group">
                  <label>이메일</label>
                  <input
                    type="email"
                    v-model="formData.email"
                    placeholder="example@email.com"
                  />
                </div>

                <div class="form-group">
                  <label>문의 유형 <span class="required">*</span></label>
                  <select v-model="formData.productCategory" :class="{ error: errors.productCategory }">
                    <option value="">선택해 주세요</option>
                    <option v-for="category in categories" :key="category" :value="category">
                      {{ category }}
                    </option>
                  </select>
                  <span v-if="errors.productCategory" class="error-message">{{ errors.productCategory }}</span>
                </div>

                <div class="form-group">
                  <label>문의 내용</label>
                  <textarea
                    v-model="formData.inquiryContent"
                    placeholder="문의하실 내용을 입력해 주세요."
                    rows="5"
                  ></textarea>
                </div>

                <button type="submit" class="btn btn-primary btn-lg btn-block" :disabled="consultationStore.isLoading">
                  {{ consultationStore.isLoading ? '신청 중...' : '상담 신청하기' }}
                </button>
              </form>
            </div>
          </div>

          <!-- 신청 완료 -->
          <div class="success-section" v-else>
            <div class="card success-card">
              <div class="success-icon">✓</div>
              <h2>상담 신청이 완료되었습니다</h2>
              <p>
                {{ formData.customerName }}님, 상담 신청이 정상적으로 접수되었습니다.<br>
                잠시 후 상담원이 연락드릴 예정입니다.
              </p>

              <div class="session-info" v-if="consultationStore.currentConsultation">
                <div class="session-code-box">
                  <span class="label">상담 코드</span>
                  <span class="code">{{ consultationStore.currentConsultation.cobrowseSessionCode }}</span>
                </div>
                <p class="session-tip">
                  상담원 연결 시 위 코드를 알려주시면<br>
                  더 빠른 상담이 가능합니다.
                </p>
              </div>

              <div class="cobrowse-section">
                <h3>실시간 화면 공유 상담</h3>
                <p>상담원과 화면을 공유하며 실시간으로 도움받으세요.</p>
                <button class="btn btn-secondary btn-lg" @click="startCobrowse">
                  화면 공유 시작하기
                </button>
              </div>

              <router-link to="/" class="back-link">
                홈으로 돌아가기
              </router-link>
            </div>
          </div>

          <!-- 안내 섹션 -->
          <div class="info-section">
            <div class="card info-card">
              <h3>상담 안내</h3>
              <ul class="info-list">
                <li>
                  <span class="icon">📞</span>
                  <div>
                    <strong>전화 상담</strong>
                    <p>평일 09:00 ~ 18:00</p>
                  </div>
                </li>
                <li>
                  <span class="icon">💬</span>
                  <div>
                    <strong>채팅 상담</strong>
                    <p>평일 09:00 ~ 18:00</p>
                  </div>
                </li>
                <li>
                  <span class="icon">🖥️</span>
                  <div>
                    <strong>화면 공유 상담</strong>
                    <p>상담원과 실시간 화면 공유</p>
                  </div>
                </li>
              </ul>
            </div>

            <div class="card cobrowse-info-card">
              <h3>화면 공유 상담이란?</h3>
              <p>
                Cobrowse.io 기술을 활용하여 상담원이 고객의 화면을<br>
                실시간으로 함께 보며 안내해 드리는 서비스입니다.
              </p>
              <ul class="feature-list">
                <li>✓ 상담원이 화면을 함께 확인</li>
                <li>✓ 원격으로 안내 포인터 제공</li>
                <li>✓ 개인정보는 자동 마스킹</li>
                <li>✓ 언제든 공유 중단 가능</li>
              </ul>
            </div>

            <div class="card contact-card">
              <h3>고객센터</h3>
              <p class="phone-number">1588-3114</p>
              <p class="hours">평일 09:00 ~ 18:00 (공휴일 제외)</p>
            </div>
          </div>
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

.consultation-content {
  padding: 40px 0 80px;
}

.content-grid {
  display: grid;
  grid-template-columns: 1fr 360px;
  gap: 32px;
}

.form-section h2 {
  font-size: 24px;
  font-weight: 700;
  margin-bottom: 8px;
}

.form-description {
  color: var(--text-light);
  margin-bottom: 32px;
}

input.error,
select.error {
  border-color: var(--error-color);
}

.error-message {
  display: block;
  color: var(--error-color);
  font-size: 13px;
  margin-top: 4px;
}

.success-section {
  grid-column: 1 / -1;
}

.success-card {
  max-width: 600px;
  margin: 0 auto;
  text-align: center;
  padding: 48px;
}

.success-icon {
  width: 80px;
  height: 80px;
  background-color: var(--success-color);
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 40px;
  margin: 0 auto 24px;
}

.success-card h2 {
  font-size: 28px;
  margin-bottom: 16px;
}

.success-card > p {
  color: var(--text-light);
  line-height: 1.8;
  margin-bottom: 32px;
}

.session-info {
  background-color: var(--bg-light);
  padding: 24px;
  border-radius: 12px;
  margin-bottom: 32px;
}

.session-code-box {
  display: flex;
  flex-direction: column;
  gap: 8px;
  margin-bottom: 12px;
}

.session-code-box .label {
  font-size: 14px;
  color: var(--text-light);
}

.session-code-box .code {
  font-size: 32px;
  font-weight: 700;
  letter-spacing: 4px;
  color: var(--primary-color);
}

.session-tip {
  font-size: 14px;
  color: var(--text-light);
}

.cobrowse-section {
  padding: 32px;
  background: linear-gradient(135deg, #fff3e0 0%, #ffe0b2 100%);
  border-radius: 12px;
  margin-bottom: 24px;
}

.cobrowse-section h3 {
  font-size: 20px;
  margin-bottom: 8px;
}

.cobrowse-section p {
  color: var(--text-light);
  margin-bottom: 20px;
}

.back-link {
  color: var(--primary-color);
  font-size: 14px;
}

.info-section {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.info-card h3 {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 20px;
}

.info-list {
  list-style: none;
}

.info-list li {
  display: flex;
  gap: 16px;
  padding: 16px 0;
  border-bottom: 1px solid var(--border-color);
}

.info-list li:last-child {
  border-bottom: none;
}

.info-list .icon {
  font-size: 24px;
}

.info-list strong {
  display: block;
  margin-bottom: 4px;
}

.info-list p {
  font-size: 14px;
  color: var(--text-light);
}

.cobrowse-info-card h3 {
  font-size: 18px;
  font-weight: 600;
  margin-bottom: 12px;
}

.cobrowse-info-card > p {
  font-size: 14px;
  color: var(--text-light);
  line-height: 1.6;
  margin-bottom: 16px;
}

.feature-list {
  list-style: none;
}

.feature-list li {
  padding: 8px 0;
  font-size: 14px;
  color: var(--text-color);
}

.contact-card {
  text-align: center;
}

.contact-card h3 {
  font-size: 16px;
  margin-bottom: 12px;
}

.phone-number {
  font-size: 28px;
  font-weight: 700;
  color: var(--primary-color);
  margin-bottom: 8px;
}

.hours {
  font-size: 14px;
  color: var(--text-light);
}
</style>
