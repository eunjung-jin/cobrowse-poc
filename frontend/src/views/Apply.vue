<script setup lang="ts">
import { ref, computed, onMounted } from 'vue'
import { useRoute, useRouter, RouterLink } from 'vue-router'
import { useProductStore } from '@/stores/product'

const route = useRoute()
const router = useRouter()
const productStore = useProductStore()

const productId = computed(() => Number(route.params.id))

const currentStep = ref(1)
const totalSteps = 4

const formData = ref({
  name: '',
  birthDate: '',
  gender: '',
  phone: '',
  email: '',
  address: '',
  insurancePeriod: '20년',
  paymentMethod: '월납',
  beneficiary: '',
  beneficiaryRelation: '',
  agreeAll: false,
  agreeTerms: false,
  agreePrivacy: false,
  agreeMarketing: false
})

const formatPrice = (price: number) => {
  return price?.toLocaleString('ko-KR') || '0'
}

const nextStep = () => {
  if (currentStep.value < totalSteps) {
    currentStep.value++
    window.scrollTo(0, 0)
  }
}

const prevStep = () => {
  if (currentStep.value > 1) {
    currentStep.value--
    window.scrollTo(0, 0)
  }
}

const toggleAgreeAll = () => {
  const value = !formData.value.agreeAll
  formData.value.agreeAll = value
  formData.value.agreeTerms = value
  formData.value.agreePrivacy = value
  formData.value.agreeMarketing = value
}

const submitApplication = () => {
  alert('가입 신청이 완료되었습니다. (POC 데모)')
  router.push('/')
}

onMounted(() => {
  productStore.fetchProductById(productId.value)
})
</script>

<template>
  <div class="apply-page">
    <div class="container">
      <div class="breadcrumb">
        <RouterLink to="/">홈</RouterLink>
        <span>/</span>
        <RouterLink to="/products">보험상품</RouterLink>
        <span>/</span>
        <span>가입신청</span>
      </div>

      <div class="apply-content">
        <div class="apply-main">
          <!-- 진행 상태 -->
          <div class="progress-bar">
            <div
              v-for="step in totalSteps"
              :key="step"
              :class="['progress-step', { active: step <= currentStep, current: step === currentStep }]"
            >
              <span class="step-number">{{ step }}</span>
              <span class="step-label">
                {{ ['가입자 정보', '보험 설계', '수익자 지정', '약관 동의'][step - 1] }}
              </span>
            </div>
          </div>

          <!-- Step 1: 가입자 정보 -->
          <div v-if="currentStep === 1" class="step-content card">
            <h2>가입자 정보 입력</h2>
            <p class="step-description">보험 가입을 위한 기본 정보를 입력해 주세요.</p>

            <div class="form-grid">
              <div class="form-group">
                <label>이름 <span class="required">*</span></label>
                <input type="text" v-model="formData.name" placeholder="홍길동" />
              </div>
              <div class="form-group">
                <label>생년월일 <span class="required">*</span></label>
                <input type="text" v-model="formData.birthDate" placeholder="1990-01-01" />
              </div>
              <div class="form-group">
                <label>성별 <span class="required">*</span></label>
                <select v-model="formData.gender">
                  <option value="">선택하세요</option>
                  <option value="male">남성</option>
                  <option value="female">여성</option>
                </select>
              </div>
              <div class="form-group">
                <label>휴대폰 번호 <span class="required">*</span></label>
                <input type="tel" v-model="formData.phone" placeholder="010-1234-5678" />
              </div>
              <div class="form-group full-width">
                <label>이메일</label>
                <input type="email" v-model="formData.email" placeholder="example@email.com" />
              </div>
              <div class="form-group full-width">
                <label>주소</label>
                <input type="text" v-model="formData.address" placeholder="서울시 강남구..." />
              </div>
            </div>
          </div>

          <!-- Step 2: 보험 설계 -->
          <div v-if="currentStep === 2" class="step-content card">
            <h2>보험 설계</h2>
            <p class="step-description">원하시는 보험 조건을 선택해 주세요.</p>

            <div class="form-grid">
              <div class="form-group">
                <label>보험 기간 <span class="required">*</span></label>
                <select v-model="formData.insurancePeriod">
                  <option value="10년">10년</option>
                  <option value="20년">20년</option>
                  <option value="30년">30년</option>
                </select>
              </div>
              <div class="form-group">
                <label>납입 방법 <span class="required">*</span></label>
                <select v-model="formData.paymentMethod">
                  <option value="월납">월납</option>
                  <option value="연납">연납 (5% 할인)</option>
                </select>
              </div>
            </div>

            <div class="premium-summary">
              <h3>예상 보험료</h3>
              <div class="premium-item">
                <span>기본 보험료</span>
                <span>{{ formatPrice(productStore.currentProduct?.monthlyPremium || 0) }}원/월</span>
              </div>
              <div class="premium-item">
                <span>할인</span>
                <span class="discount">- 0원</span>
              </div>
              <div class="premium-total">
                <span>월 납입 보험료</span>
                <span class="total-price">{{ formatPrice(productStore.currentProduct?.monthlyPremium || 0) }}원</span>
              </div>
            </div>
          </div>

          <!-- Step 3: 수익자 지정 -->
          <div v-if="currentStep === 3" class="step-content card">
            <h2>수익자 지정</h2>
            <p class="step-description">보험금 수익자를 지정해 주세요.</p>

            <div class="form-grid">
              <div class="form-group">
                <label>수익자 이름 <span class="required">*</span></label>
                <input type="text" v-model="formData.beneficiary" placeholder="수익자 이름" />
              </div>
              <div class="form-group">
                <label>가입자와의 관계 <span class="required">*</span></label>
                <select v-model="formData.beneficiaryRelation">
                  <option value="">선택하세요</option>
                  <option value="spouse">배우자</option>
                  <option value="child">자녀</option>
                  <option value="parent">부모</option>
                  <option value="sibling">형제자매</option>
                  <option value="legal">법정상속인</option>
                </select>
              </div>
            </div>
          </div>

          <!-- Step 4: 약관 동의 -->
          <div v-if="currentStep === 4" class="step-content card">
            <h2>약관 동의</h2>
            <p class="step-description">보험 가입을 위한 약관에 동의해 주세요.</p>

            <div class="agreement-section">
              <div class="agreement-all" @click="toggleAgreeAll">
                <input type="checkbox" v-model="formData.agreeAll" />
                <label>전체 동의</label>
              </div>

              <div class="agreement-list">
                <div class="agreement-item">
                  <input type="checkbox" v-model="formData.agreeTerms" />
                  <label>보험약관 동의 <span class="required">(필수)</span></label>
                  <a href="#" class="view-link">보기</a>
                </div>
                <div class="agreement-item">
                  <input type="checkbox" v-model="formData.agreePrivacy" />
                  <label>개인정보 수집 및 이용 동의 <span class="required">(필수)</span></label>
                  <a href="#" class="view-link">보기</a>
                </div>
                <div class="agreement-item">
                  <input type="checkbox" v-model="formData.agreeMarketing" />
                  <label>마케팅 정보 수신 동의 (선택)</label>
                  <a href="#" class="view-link">보기</a>
                </div>
              </div>
            </div>
          </div>

          <!-- 버튼 영역 -->
          <div class="step-actions">
            <button v-if="currentStep > 1" class="btn btn-outline" @click="prevStep">
              이전
            </button>
            <button v-if="currentStep < totalSteps" class="btn btn-primary" @click="nextStep">
              다음
            </button>
            <button v-if="currentStep === totalSteps" class="btn btn-primary" @click="submitApplication">
              가입 신청
            </button>
          </div>
        </div>

        <!-- 사이드바 -->
        <div class="apply-sidebar">
          <div class="product-summary card">
            <h3>선택 상품</h3>
            <div class="product-info" v-if="productStore.currentProduct">
              <span class="badge badge-category">{{ productStore.currentProduct.category }}</span>
              <h4>{{ productStore.currentProduct.name }}</h4>
              <div class="summary-item">
                <span>월 보험료</span>
                <span class="price">{{ formatPrice(productStore.currentProduct.monthlyPremium) }}원</span>
              </div>
              <div class="summary-item">
                <span>보장금액</span>
                <span>{{ productStore.currentProduct.coverageAmount }}</span>
              </div>
            </div>
          </div>

          <div class="help-card card">
            <h4>도움이 필요하신가요?</h4>
            <p>상담원과 화면을 공유하며<br>실시간으로 도움받으세요.</p>
            <RouterLink to="/consultation" class="btn btn-outline btn-block">
              상담 신청
            </RouterLink>
            <p class="phone">고객센터: 1588-3114</p>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<style scoped>
.apply-page {
  padding: 40px 0 80px;
  background-color: var(--bg-light);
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

.apply-content {
  display: grid;
  grid-template-columns: 1fr 320px;
  gap: 32px;
}

.progress-bar {
  display: flex;
  justify-content: space-between;
  margin-bottom: 32px;
  position: relative;
}

.progress-bar::before {
  content: '';
  position: absolute;
  top: 16px;
  left: 0;
  right: 0;
  height: 2px;
  background-color: var(--border-color);
  z-index: 0;
}

.progress-step {
  display: flex;
  flex-direction: column;
  align-items: center;
  position: relative;
  z-index: 1;
}

.step-number {
  width: 32px;
  height: 32px;
  border-radius: 50%;
  background-color: white;
  border: 2px solid var(--border-color);
  display: flex;
  align-items: center;
  justify-content: center;
  font-weight: 600;
  margin-bottom: 8px;
  transition: all 0.3s;
}

.progress-step.active .step-number {
  background-color: var(--primary-color);
  border-color: var(--primary-color);
  color: white;
}

.step-label {
  font-size: 12px;
  color: var(--text-light);
}

.progress-step.current .step-label {
  color: var(--primary-color);
  font-weight: 500;
}

.step-content {
  margin-bottom: 24px;
}

.step-content h2 {
  font-size: 24px;
  font-weight: 700;
  margin-bottom: 8px;
}

.step-description {
  color: var(--text-light);
  margin-bottom: 32px;
}

.form-grid {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 20px;
}

.form-group.full-width {
  grid-column: 1 / -1;
}

.premium-summary {
  margin-top: 32px;
  padding-top: 24px;
  border-top: 1px solid var(--border-color);
}

.premium-summary h3 {
  font-size: 18px;
  margin-bottom: 16px;
}

.premium-item {
  display: flex;
  justify-content: space-between;
  padding: 12px 0;
  color: var(--text-light);
}

.discount {
  color: var(--error-color);
}

.premium-total {
  display: flex;
  justify-content: space-between;
  padding: 16px 0;
  border-top: 1px solid var(--border-color);
  margin-top: 8px;
  font-weight: 600;
}

.total-price {
  font-size: 24px;
  color: var(--primary-color);
}

.agreement-section {
  margin-top: 16px;
}

.agreement-all {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 16px;
  background-color: var(--bg-light);
  border-radius: 8px;
  margin-bottom: 16px;
  cursor: pointer;
}

.agreement-all label {
  font-weight: 600;
  font-size: 16px;
  cursor: pointer;
}

.agreement-list {
  display: flex;
  flex-direction: column;
  gap: 12px;
}

.agreement-item {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 12px 0;
  border-bottom: 1px solid var(--border-color);
}

.agreement-item label {
  flex: 1;
}

.view-link {
  color: var(--primary-color);
  font-size: 14px;
}

.step-actions {
  display: flex;
  gap: 16px;
  justify-content: flex-end;
}

.step-actions .btn {
  min-width: 120px;
}

.product-summary h3 {
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 16px;
  padding-bottom: 12px;
  border-bottom: 1px solid var(--border-color);
}

.product-summary h4 {
  font-size: 18px;
  font-weight: 600;
  margin: 12px 0 16px;
}

.summary-item {
  display: flex;
  justify-content: space-between;
  padding: 8px 0;
  font-size: 14px;
}

.summary-item .price {
  font-weight: 600;
  color: var(--primary-color);
}

.help-card {
  text-align: center;
}

.help-card h4 {
  font-size: 16px;
  margin-bottom: 8px;
}

.help-card p {
  font-size: 14px;
  color: var(--text-light);
  margin-bottom: 16px;
}

.help-card .phone {
  margin-top: 16px;
  font-weight: 600;
  color: var(--text-color);
}

.apply-sidebar {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.apply-sidebar .card {
  position: sticky;
  top: 90px;
}
</style>
