<script setup lang="ts">
</script>

<template>
  <footer class="footer">
    <div class="container">
      <div class="footer-content">
        <div class="footer-section">
          <h4>삼성생명 다이렉트</h4>
          <p>인터넷으로 간편하게 가입하는 보험</p>
          <p class="contact">고객센터: 1588-3114</p>
        </div>
        <div class="footer-section">
          <h5>서비스</h5>
          <ul>
            <li><a href="#">보험상품 안내</a></li>
            <li><a href="#">보험료 계산</a></li>
            <li><a href="#">가입 안내</a></li>
          </ul>
        </div>
        <div class="footer-section">
          <h5>고객지원</h5>
          <ul>
            <li><a href="#">자주 묻는 질문</a></li>
            <li><a href="#">상담 신청</a></li>
            <li><a href="#">약관 조회</a></li>
          </ul>
        </div>
        <div class="footer-section">
          <h5>회사정보</h5>
          <ul>
            <li><a href="#">회사소개</a></li>
            <li><a href="#">개인정보처리방침</a></li>
            <li><a href="#">이용약관</a></li>
          </ul>
        </div>
      </div>
      <div class="footer-bottom">
        <p>&copy; 2024 삼성생명 다이렉트 POC. All rights reserved.</p>
        <p class="disclaimer">본 사이트는 Cobrowse.io POC 데모용입니다.</p>
      </div>
    </div>
  </footer>
</template>

<style scoped>
.footer {
  background-color: #2c3e50;
  color: #fff;
  padding: 48px 0 24px;
  margin-top: 60px;
}

.footer-content {
  display: grid;
  grid-template-columns: 2fr 1fr 1fr 1fr;
  gap: 40px;
  margin-bottom: 40px;
}

.footer-section h4 {
  font-size: 20px;
  margin-bottom: 12px;
}

.footer-section h5 {
  font-size: 16px;
  margin-bottom: 16px;
  color: #ecf0f1;
}

.footer-section p {
  color: #bdc3c7;
  font-size: 14px;
  line-height: 1.8;
}

.footer-section .contact {
  margin-top: 16px;
  font-size: 18px;
  font-weight: 600;
  color: #fff;
}

.footer-section ul {
  list-style: none;
}

.footer-section ul li {
  margin-bottom: 8px;
}

.footer-section ul li a {
  color: #bdc3c7;
  font-size: 14px;
  transition: color 0.2s;
}

.footer-section ul li a:hover {
  color: #fff;
}

.footer-bottom {
  border-top: 1px solid #34495e;
  padding-top: 24px;
  text-align: center;
}

.footer-bottom p {
  color: #7f8c8d;
  font-size: 13px;
}

.footer-bottom .disclaimer {
  margin-top: 8px;
  color: #95a5a6;
}
</style>
