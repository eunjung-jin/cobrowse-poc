# Cobrowse.io POC - 삼성생명 다이렉트

삼성생명 다이렉트 스타일의 인터넷 보험가입 웹사이트 POC입니다.
Cobrowse.io를 활용하여 고객과 상담원 간 실시간 화면 공유 기능을 제공합니다.

## 프로젝트 구조

```
cobrowse-poc/
├── frontend/          # Vue3 + TypeScript 프론트엔드
│   ├── src/
│   │   ├── components/    # 공통 컴포넌트
│   │   ├── views/         # 페이지 컴포넌트
│   │   ├── stores/        # Pinia 상태관리
│   │   ├── api/           # API 호출
│   │   ├── types/         # TypeScript 타입
│   │   └── styles/        # 전역 스타일
│   └── package.json
│
└── backend/           # Spring Boot 백엔드
    └── src/main/java/com/samsung/life/
        ├── controller/    # REST API 컨트롤러
        ├── service/       # 비즈니스 로직
        ├── repository/    # 데이터 접근
        ├── entity/        # JPA 엔티티
        ├── dto/           # 데이터 전송 객체
        └── config/        # 설정
```

## 기술 스택

### Frontend
- Vue 3 (Composition API)
- TypeScript
- Pinia (상태관리)
- Vue Router
- Axios
- Vite

### Backend
- Java 17
- Spring Boot 3.2
- Spring Data JPA
- H2 Database (인메모리)
- Lombok

### 화면 공유
- Cobrowse.io SDK

## 주요 기능

1. **보험 상품 조회**
   - 카테고리별 상품 필터링
   - 상품 상세 정보 조회

2. **보험 가입 신청**
   - 단계별 가입 프로세스
   - 가입자 정보 입력
   - 약관 동의

3. **상담 신청**
   - 상담 요청 폼
   - 세션 코드 발급

4. **화면 공유 (Cobrowse.io)**
   - 실시간 화면 공유
   - 세션 코드 기반 연결
   - 플로팅 위젯

## 실행 방법

### 1. Backend 실행

```bash
cd backend

# Gradle Wrapper 권한 부여 (최초 1회)
chmod +x gradlew

# 빌드 및 실행
./gradlew bootRun
```

백엔드 서버: http://localhost:8080

### 2. Frontend 실행

```bash
cd frontend

# 의존성 설치
npm install

# 개발 서버 실행
npm run dev
```

프론트엔드 서버: http://localhost:5173

## Cobrowse.io 설정

### 1. Cobrowse.io 계정 생성
https://cobrowse.io 에서 계정을 생성하고 License Key를 발급받습니다.

### 2. 프론트엔드 설정
`frontend/src/components/CobrowseWidget.vue` 파일에서 라이센스 키를 설정합니다:

```javascript
window.CobrowseIO.license = 'YOUR_LICENSE_KEY'
```

### 3. 백엔드 설정 (선택사항)
`backend/src/main/resources/application.yml` 파일에서 API 키를 설정합니다:

```yaml
cobrowse:
  api-key: YOUR_COBROWSE_API_KEY
  license-key: YOUR_COBROWSE_LICENSE_KEY
```

## API 엔드포인트

### 보험 상품
- `GET /api/products` - 전체 상품 조회
- `GET /api/products/{id}` - 상품 상세 조회
- `GET /api/products/category/{category}` - 카테고리별 조회
- `GET /api/products/popular` - 인기 상품 조회

### 상담 신청
- `POST /api/consultations` - 상담 신청
- `GET /api/consultations/pending` - 대기 중인 상담 조회
- `GET /api/consultations/session/{code}` - 세션 코드로 조회
- `PATCH /api/consultations/{id}/status` - 상태 업데이트
- `PATCH /api/consultations/{id}/cobrowse-session` - Cobrowse 세션 연결

## 화면 구성

| 페이지 | 경로 | 설명 |
|--------|------|------|
| 홈 | `/` | 메인 랜딩 페이지 |
| 보험상품 | `/products` | 상품 목록 |
| 상품상세 | `/products/:id` | 상품 상세 정보 |
| 가입신청 | `/apply/:id` | 보험 가입 프로세스 |
| 상담신청 | `/consultation` | 상담 요청 |

## 데모 모드

Cobrowse.io License Key가 없어도 기본 기능을 테스트할 수 있습니다.
화면 공유 버튼 클릭 시 임시 세션 코드가 생성됩니다.

## 주의사항

- 이 프로젝트는 POC(Proof of Concept) 목적으로 제작되었습니다.
- 실제 보험 가입 기능은 포함되어 있지 않습니다.
- H2 인메모리 데이터베이스를 사용하므로 서버 재시작 시 데이터가 초기화됩니다.
