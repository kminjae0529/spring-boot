# 🍃 study03 — 3계층 구조와 MyBatis로 DB 저장하기

> **배우는 것**: Controller · Service · Mapper 역할 분리 · DTO와 Entity · MyBatis · `@PathVariable`  
> **환경**: Java 21 · Spring Boot 4.1.2 · Maven · MySQL(`hanip_delivery11`) · MyBatis 4.1.0  
> 이전 [study02](../study02/README.md) · 전체 정리 [루트 README](../README.md)

**함께 볼 문서**: [Customer 구현 순서](CUSTOMER_DEV_GUIDE.md) · [패키지별 실습 가이드](PACKAGE_STRUCTURE_GUIDE.md)

## 목차

1. [실행 방법과 API 목록](#s1)
2. [계층 구조](#s2)
3. [코드 흐름: 고객 등록](#s3)
4. [코드 흐름: 쿠폰 조회](#s4)
5. [추가 개념](#s5)
6. [자주 겪는 오류](#s6)
7. [프론트 ↔ 백엔드 통신](#s7)

---

<a id="s1"></a>
## 1. 실행 방법과 API 목록

1. MySQL에 `hanip_delivery11` 데이터베이스와 테이블을 준비합니다. 테이블을 만드는 SQL은 이 저장소에 없습니다.
2. `application.yaml`의 `username`과 `password`를 내 환경에 맞춥니다.
3. 서버를 실행합니다.

```bash
./mvnw spring-boot:run
```

Swagger 주소는 `http://localhost:8080/swagger-ui/index.html`입니다. study01·02와 달리 `/doc` 설정이 없습니다. 쓰고 싶으면 `application.yaml`에 추가하세요.

```yaml
springdoc:
  swagger-ui:
    path: /doc
```

| 도메인 | 메서드 | 주소 | 상태 |
| :--- | :--- | :--- | :--- |
| customer | `POST` | `/api/customers` | 구현됨 |
| restaurant | `POST` | `/api/restaurants` | 구현됨 |
| customerCoupon | `GET` | `/api/customers/{customerId}/coupons` | 구현됨 |
| customerCoupon | `GET` | `/api/customers/{customerId}/coupons/{customerCouponId}` | 구현됨 |
| coupon | `POST` | `/api/coupons` | **미구현** (Controller와 Service가 비어 있어 404) |

> 💡 **연습**: `coupon`은 DTO, Entity, Mapper, XML까지 만들어져 있습니다. customer 코드를 보고 Service와 Controller를 채워 완성해 보세요.

---

<a id="s2"></a>
## 2. 계층 구조

<img src="architecture_guide.jpg" alt="데이터 흐름과 6단계 개발 로드맵" width="100%">

```mermaid
flowchart LR
    F["프론트"] <-->|"DTO (JSON)"| C["Controller<br/>접수 창구"]
    C <-->|DTO| S["Service<br/>업무 규칙"]
    S <-->|Entity| M["Mapper + XML<br/>SQL 실행"]
    M <--> D[("MySQL")]
```

| 계층 | 하는 일 | 하지 않는 일 |
| :--- | :--- | :--- |
| Controller | 주소 연결, 입력 받기, 응답 돌려주기 | SQL 실행, 업무 규칙 판단 |
| Service | 업무 규칙, DTO ↔ Entity 변환 | HTTP 요청·응답 다루기 |
| Mapper | SQL 실행, 결과를 객체로 변환 | 업무 규칙 판단 |

**나누는 이유**: SQL이 바뀌면 XML만, 주소가 바뀌면 Controller만 고치면 됩니다. 같은 업무 규칙을 여러 Controller가 함께 쓸 수도 있습니다.

### DTO와 Entity를 나누는 이유

| | 담는 것 | 고객 예시 |
| :--- | :--- | :--- |
| Request DTO | 프론트가 보내는 값 | `id`, `joinedAt` 없음 (서버와 DB가 정함) |
| Entity | DB 테이블의 한 줄 | `customerId`부터 `joinedAt`까지 전부 |
| Response DTO | 프론트에 보여 줄 값 | 비밀번호 같은 값은 여기서 제외 |

---

<a id="s3"></a>
## 3. 코드 흐름: 고객 등록

```java
// Controller: JSON → DTO
@PostMapping
public CustomerResponse create(@RequestBody CustomerCreateRequest request) {
    return customerService.create(request);
}

// Service
public CustomerResponse create(CustomerCreateRequest request) {
    Customer customer = request.toCustomer();   // 1. DTO → Entity (customerId = 0)
    customerMapper.insert(customer);            // 2. 저장. customer에 발급된 번호가 채워짐
    return customer.toCustomerResponse();       // 3. Entity → 응답 DTO
}
```

```xml
<insert id="insert" useGeneratedKeys="true" keyProperty="customerId" ...>
```

* `useGeneratedKeys` + `keyProperty`: DB가 만든 `auto_increment` 번호를 **넘겨준 객체의 `customerId`에** 채웁니다. `insert()`의 반환값은 번호가 아니라 **저장된 행의 개수**입니다.
* `insert into customers values (default, ...)`처럼 컬럼 이름을 생략하면 테이블의 컬럼 순서에 의존합니다. 컬럼을 적어 두는 편이 안전합니다.

```sql
insert into customers (name, phone, email) values (#{name}, #{phone}, #{email})
```

---

<a id="s4"></a>
## 4. 코드 흐름: 쿠폰 조회

```java
@RequestMapping("/api/customers/{customerId}/coupons")   // 주소 안의 값
...
@GetMapping
public List<CustomerCouponResponse> getAll(@PathVariable int customerId) { ... }
```

```java
return customerCouponMapper.findAll(customerId)          // List<CustomerCoupon>
        .stream()                                        // 하나씩 흘려보내며
        .map(CustomerCoupon::toCustomerCouponResponse)   // 응답 DTO로 바꾸고
        .toList();                                       // 다시 List로
```

**개선해 볼 점**

* 단건 조회 `getId()`는 없는 번호를 요청하면 `null`을 반환해서 **200 + 빈 본문**이 나갑니다. 404가 더 정확합니다. study05의 `BusinessException`이 그 해결책입니다.
* `getId()`는 주소의 `customerId`를 조회에 쓰지 않습니다. `/api/customers/1/coupons/5`로 **다른 고객의 5번 쿠폰도 조회**됩니다. SQL에 `and customer_id = #{customerId}` 조건을 추가해야 합니다.

---

<a id="s5"></a>
## 5. 추가 개념

### `#{}`와 `${}`

| | 동작 | 안전성 |
| :--- | :--- | :--- |
| `#{name}` | `?` 자리를 만들고 값을 따로 전달 | ✅ 안전 |
| `${name}` | SQL 글자 안에 그대로 끼워 넣음 | ❌ SQL 인젝션 위험 |

`where name = '${name}'`에 `' or '1'='1`이 들어오면 조건이 항상 참이 되어 모든 행이 조회됩니다. **값은 언제나 `#{}`로** 넣습니다.

### `@Transactional`: 전부 성공하거나 전부 취소

아직 실습 코드에는 없습니다. 한 메서드에서 INSERT나 UPDATE를 두 번 이상 할 때 필요합니다.

```java
@Transactional
public void order(OrderRequest request) {
    orderMapper.insert(order);        // 1. 주문 저장
    couponMapper.markUsed(couponId);  // 2. 여기서 예외가 나면 1번도 취소됨
}
```

기본 설정에서는 `RuntimeException`과 `Error`가 메서드 밖으로 던져질 때 취소됩니다. `try-catch`로 삼키면 취소되지 않습니다.

### 필드 주입과 생성자 주입

study03은 `@Autowired` 필드 주입을 씁니다. study05부터는 `private final` + `@RequiredArgsConstructor`로 바꿉니다. 값이 바뀌지 않고, 테스트할 때 원하는 객체를 넣기 쉽습니다.

### `boolean isXxx` 필드와 JSON 이름

Lombok은 `boolean isOpen`의 getter를 `isOpen()`으로 만들고, Jackson은 앞의 `is`를 떼어 **JSON 이름을 `open`으로** 봅니다.

| 보낸 JSON | 자바가 받은 값 |
| :--- | :--- |
| `{"isOpen": true}` | `isOpen = false` ❌ 모르는 이름이라 조용히 무시 |
| `{"open": true}` | `isOpen = true` ✅ |

`RestaurantCreateRequest.isOpen`과 `CouponCreateRequest.isActive`가 여기에 해당합니다. 필드 이름을 `open`, `active`로 짓거나 `@JsonProperty("isOpen")`을 붙여 해결합니다.

---

<a id="s6"></a>
## 6. 자주 겪는 오류

| 증상 | 원인 | 해결 |
| :--- | :--- | :--- |
| `Communications link failure` | MySQL이 꺼져 있거나 주소·포트가 다름 | MySQL 실행, `url` 확인 |
| `Access denied for user` | 계정이나 비밀번호가 다름 | `application.yaml` 확인 |
| `Invalid bound statement (not found)` | XML의 `namespace`·`id`가 인터페이스와 다름, XML 위치가 다름 | 철자와 `mapper-locations` 확인 |
| `There is no getter for property` | `#{}` 안의 이름과 필드명이 다름 | 대소문자까지 맞추기 |
| 조회했는데 일부 필드가 `null` | `customer_id` → `customerId` 변환이 꺼짐 | `map-underscore-to-camel-case: true` |
| 저장 후 ID가 0 | `useGeneratedKeys` 누락, 또는 `insert(request.toCustomer())`처럼 새 객체를 바로 넘김 | 변수에 담은 뒤 그 변수를 넘기기 |

---

<a id="s7"></a>
## 7. 프론트 ↔ 백엔드 통신

React 화면의 고객 정보를 `customers` 테이블까지 저장합니다.

### ① 백엔드: React의 요청 허용하기

study03에는 CORS 설정이 없어서 React에서 호출하면 막힙니다. 컨트롤러마다 `@CrossOrigin`을 붙여도 되지만, 설정 클래스 하나로 전체에 적용할 수 있습니다. 연습용이라 저장소에는 없으니 `global/config/WebConfig.java`로 만들어 보세요.

```java
package com.korai.study03.global.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:5173")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE");
    }
}
```

### ② 프론트: 고객 등록 (JSON 본문)

```bash
npm install axios
```

```js
import axios from "axios";

const createCustomer = async () => {
  const response = await axios.post("http://localhost:8080/api/customers", {
    name: "홍길동",
    phone: "010-1234-5678",
    email: "hong@example.com",
    birthDate: "2000-01-15",   // LocalDate는 "yyyy-MM-dd" 글자로
    district: "강남구",
    address: "테헤란로 1",
    grade: "BRONZE",
    marketingAgreed: true,
  });

  console.log(response.data.id); // DB가 발급한 번호
};
```

`axios`는 `fetch`와 달리 `JSON.stringify()`와 `Content-Type`을 자동으로 처리합니다.

### ③ 프론트: 쿠폰 조회 (주소에 값 담기)

```js
const getCoupons = async (customerId) => {
  const response = await axios.get(
    `http://localhost:8080/api/customers/${customerId}/coupons`
  );
  return response.data; // [{ id, customerId, couponId, issuedAt, ... }]
};
```

### 값이 변하는 과정

```text
JS 객체          { name: "홍길동", birthDate: "2000-01-15" }
  ↓ axios
JSON            {"name":"홍길동","birthDate":"2000-01-15"}
  ↓ @RequestBody
Request DTO     CustomerCreateRequest(name=홍길동, birthDate=2000-01-15)
  ↓ toCustomer()
Entity          Customer(customerId=0, name=홍길동, ..., joinedAt=지금)
  ↓ insert
DB              customer_id = 1 발급
  ↓ toCustomerResponse()
JSON            {"id":1,"name":"홍길동", ...}
  ↓
JS 객체          response.data.id === 1
```

### 자바 타입별로 보내는 법

| 자바 필드 | JS에서 보낼 값 | 주의 |
| :--- | :--- | :--- |
| `String` | `"홍길동"` | |
| `int` | `25` | `input` 값은 글자이므로 `Number(value)`로 변환 |
| `boolean` | `true` | 체크박스는 `e.target.value`가 아니라 `e.target.checked` |
| `LocalDate` | `"2000-01-15"` | `"2000/01/15"`는 400 |
| `LocalDateTime` | `"2026-12-23T14:30:00"` | 날짜와 시간 사이에 `T` |

이름이 다르면 오류 없이 `null`이나 `0`이 들어갑니다. 값이 비어 있으면 **키 이름의 철자부터** 확인하세요.

입력값 검증, 에러 메시지 표시, 페이징, 파일 업로드는 [루트 README의 마지막 장](../README.md#part12)에서 이어집니다.
