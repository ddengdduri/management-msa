# Management MSA Project

Spring Cloud 기반의 마이크로서비스 아키텍처 프로젝트입니다.

## 🚀 자동 설정 반영 시스템

이 프로젝트는 **GitHub 저장소와 연동된 자동 설정 반영 시스템**을 구현했습니다.

### 📋 구성 요소

-   **Config Server** (포트: 8888): 중앙 설정 관리 서버
-   **Spring Cloud Bus**: 설정 변경 이벤트 전파
-   **RabbitMQ**: 메시지 브로커
-   **GitHub Webhook**: 설정 변경 감지

### 🔧 설정 방법

#### 1. RabbitMQ 설치 및 실행

```bash
# Docker로 RabbitMQ 실행
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:management
```

#### 2. 서비스 실행 순서

1. **Eureka Server** (포트: 8761)
2. **Config Server** (포트: 8888)
3. **Authorization Service** (포트: 8081)
4. **User Service** (포트: 8082)
5. **HR Service** (포트: 8083)
6. **API Gateway** (포트: 8080)

#### 3. GitHub Webhook 설정

1. GitHub 저장소에서 **Settings** → **Webhooks** 이동
2. **Add webhook** 클릭
3. 설정:
    - **Payload URL**: `http://your-server:8888/webhook`
    - **Content type**: `application/json`
    - **Events**: `Just the push event`
    - **Secret**: `your-webhook-secret` (Config Server의 application.yml과 동일)

### 🔄 자동 설정 반영 과정

1. **설정 변경**: `config-repo/` 디렉토리의 설정 파일 수정
2. **GitHub 푸시**: 변경사항을 GitHub에 푸시
3. **Webhook 감지**: Config Server가 GitHub Webhook을 통해 변경 감지
4. **이벤트 전파**: Spring Cloud Bus를 통해 모든 서비스에 설정 변경 이벤트 전파
5. **자동 반영**: 모든 서비스가 새로운 설정을 자동으로 적용

### 📁 설정 파일 구조

```
config-repo/
├── application.yml          # 공통 설정
├── api-gateway.yml         # API Gateway 설정
├── authorization-service.yml # Authorization Service 설정
├── hr-service.yml          # HR Service 설정
└── user-service.yml        # User Service 설정
```

### 🛠️ 수동 설정 새로고침

특정 서비스의 설정을 수동으로 새로고침하려면:

```bash
# 모든 서비스 새로고침
curl -X POST http://localhost:8888/actuator/bus-refresh

# 특정 서비스만 새로고침
curl -X POST http://localhost:8888/actuator/bus-refresh/user-service
```

### 📊 모니터링

-   **Config Server**: http://localhost:8888/actuator
-   **Eureka Dashboard**: http://localhost:8761
-   **RabbitMQ Management**: http://localhost:15672 (guest/guest)

### 🔍 로그 확인

설정 변경 시 각 서비스의 로그에서 다음과 같은 메시지를 확인할 수 있습니다:

```
Configuration refreshed for [Service Name]: [Event Source]
```

### ⚠️ 주의사항

1. **RabbitMQ 필수**: Spring Cloud Bus가 정상 작동하려면 RabbitMQ가 실행 중이어야 합니다.
2. **네트워크 접근성**: GitHub Webhook이 Config Server에 접근할 수 있어야 합니다.
3. **보안**: 프로덕션 환경에서는 Webhook Secret을 안전하게 관리하세요.

### 🎯 장점

-   ✅ **자동화**: 설정 변경 시 수동 재시작 불필요
-   ✅ **실시간 반영**: GitHub 푸시 즉시 모든 서비스에 반영
-   ✅ **중앙 관리**: 모든 설정을 한 곳에서 관리
-   ✅ **버전 관리**: Git을 통한 설정 변경 이력 추적
-   ✅ **롤백 가능**: 이전 설정으로 쉽게 되돌리기 가능
