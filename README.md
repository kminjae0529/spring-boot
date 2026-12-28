# 🍃 Spring Boot 학습 노트

> **저장소**: [https://github.com/kminjae0529/spring-boot](https://github.com/kminjae0529/spring-boot)  
> 스프링 부트를 공부하며 만든 실습 코드와 개념 정리입니다. **왜 이렇게 작성하는지**, **내부에서 어떻게 동작하는지**, **실습 중 생긴 질문과 답**을 함께 기록합니다.

### 📁 실습 프로젝트

| 프로젝트 | 주제 | 빌드 | 정리 |
| :--- | :--- | :--- | :--- |
| `study01` | `@Controller` / `@RestController`, HTTP 메서드, Swagger | Maven | [README](study01/README.md) |
| `study02` | REST 주소, `List`·`Map` → JSON 변환 | Maven | [README](study02/README.md) |
| `study03` | 3계층 구조, DTO·Entity, MyBatis | Maven | [README](study03/README.md) |
| `study04` | IoC 컨테이너, DI | Gradle | [9부](#part9) |
| `study05` | React 연동, 페이징, 검증, 예외 처리 | Gradle | [8부](#part8) |
| `study06` | Spring Security, CORS, `@Bean`, 회원가입 · 이메일 전송 · JWT 로그인(RefreshToken) | Gradle | [9부](#part9) · [PDF 가이드](docs/study06/study06_회원가입_및_이메일_완벽정리.pdf) |

### 📄 PDF 문서 바로가기

| 프로젝트 | PDF 파일 (클릭 시 바로 이동) | 수록 내용 | 분량 |
| :--- | :--- | :--- | :---: |
| `study06` | [study06_회원가입_및_이메일_완벽정리.pdf](docs/study06/study06_회원가입_및_이메일_완벽정리.pdf) | DB 3-Table 회원가입(MyBatis · BCrypt · `@Valid` · `@Transactional`) + Gmail SMTP 이메일 전송 · 이메일 인증 확장 설계 | 10p |

### 📖 목차

1. [프로젝트 생성과 환경 설정](#part1)
2. [3-Tier 아키텍처와 6단계 구현 순서](#part2)
3. [패키지별 클래스와 코드 작동 원리 (`study03`)](#part3)
4. [핵심 개념 Q&A](#part4)
5. [IoC, DI, 멀티스레드](#part5)
6. [`@Component` 계층 구조와 Bean 등록](#part6)
7. [자주 겪는 4대 에러](#part7)
8. [`study05`: React 연동, `.env`, 페이징, 검증](#part8)
9. [`study04` · `study06`: DI 실습과 Spring Security](#part9)
10. [함께 알아 두면 좋은 개념](#part10)
11. [GitHub에 올리기](#part11)
12. **[프론트엔드 ↔ 백엔드 통신 방법](#part12)** ← 프론트의 정보를 백엔드로 넘기는 방법

---

<a id="part1"></a>
## 🛠️ 1부. 프로젝트 초기 생성 & 필수 환경 설정

새로운 프로젝트를 만들 때 혼자서도 헤매지 않도록, 실제 IntelliJ 화면의 클릭 위치와 각 설정의 역할을 정리했습니다.

<img src="intellij_setup_guide.jpg" alt="IntelliJ 프로젝트 생성 초기 설정 가이드" width="100%">

### 🔴 IntelliJ 화면 번호별 클릭 위치 & 기능 이유

| 번호 | 화면 위치 | 해야 할 일 | 기능 및 이 코드가 필요한 이유 |
| :---: | :--- | :--- | :--- |
| **①** | **종속성 선택 목록** | 아래 4개 라이브러리 검색 후 체크 | 웹 서버 구동, 코드 단축, 자동 재시작, API 문서화 엔진 탑재 |
| **②** | **추가된 종속성** | 4개가 잘 들어갔는지 눈으로 검토 | 빠진 라이브러리가 없는지 최종 확인 |
| **③** | **[생성(C)] 버튼** | 파란색 버튼 클릭 | Maven 기반 스프링 부트 프로젝트 뼈대 생성 및 라이브러리 다운로드 |
| **④** | **우측 하단 알림창** | **`[어노테이션 처리 활성화]`** 클릭 | **★필수:** 롬복의 `@Getter`, `@Setter` 바이트코드 컴파일 지원 (안 누르면 에러 발생) |

---

### 📦 4대 필수 의존성(Dependencies)의 역할과 존재 이유

1. **`Spring Web` (`spring-boot-starter-webmvc`)**
   * *Spring Boot 3까지의 이름은 `spring-boot-starter-web`이며, 이 저장소가 쓰는 Boot 4에서는 `webmvc`입니다.*
   * **역할**: 스프링 웹 MVC 프레임워크 + **내장 톰캣(Apache Tomcat) 웹 서버** 탑재
   * **왜 넣어야 하나요?**: 톰캣 서버를 별도로 설치/세팅하지 않아도 스프링 부트 실행만으로 8080 포트 웹 서버가 열리며, 브라우저의 HTTP 요청(`GET`, `POST` 등)을 받아 처리하는 컨트롤러 환경을 만듭니다.

2. **`Lombok` (`lombok`)**
   * **역할**: 자바의 보일러플레이트(Getter, Setter, toString, 생성자 등) 자동 생성
   * **왜 넣어야 하나요?**: 필드가 10개인 클래스에서 수십 줄의 코드를 일일이 작성할 필요 없이 `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor` 어노테이션 한 줄로 해결해 가독성을 극대화합니다.

3. **`Spring Boot DevTools`**
   * **역할**: 코드 변경 시 애플리케이션 자동 재시작(Automatic Restart)
   * **왜 넣어야 하나요?**: 자바 코드나 설정을 수정할 때마다 매번 수동으로 서버를 종료하고 다시 켜는 시간을 절약해 줍니다.

4. **`SpringDoc OpenAPI (Swagger UI)` (`springdoc-openapi-starter-webmvc-ui`)**
   * **역할**: 브라우저 웹 페이지에서 API를 문서화하고 직접 테스트할 수 있는 GUI 제공
   * **왜 넣어야 하나요?**: `POST`, `PUT`, `DELETE` 요청은 브라우저 주소창으로 직접 테스트할 수 없습니다. Postman 같은 별도 툴 없이도 브라우저(`http://localhost:8080/doc`)에서 [Try it out] 버튼으로 바로 테스트하고 프론트엔드 개발자와 소통할 수 있습니다.

---

### ⚙️ 환경설정 파일 상세 분석 (`application.yaml`)

`study03` 설정에 `server`와 `springdoc` 항목을 더한 예시입니다. 실제 `study03`에는 이 두 항목이 없어서 포트는 기본값 8080, Swagger 주소는 `/swagger-ui/index.html`입니다.

```yaml
server:
  port: 8080 # 내장 톰캣이 열어줄 HTTP 포트 번호

spring:
  datasource:
    # JDBC URL: 로컬 MySQL 서버 3306 포트의 hanip_delivery11 데이터베이스 지정
    url: jdbc:mysql://localhost:3306/hanip_delivery11
    username: root
    password: <내_DB_비밀번호> # 실무에서는 .env로 분리 (8부 참고)
    driver-class-name: com.mysql.cj.jdbc.Driver

# ⚠️ mybatis 설정은 spring 하위가 아니라 최상위(들여쓰기 0칸)에 위치해야 합니다!
mybatis:
  # Mapper XML 파일의 물리적 위치를 지정 (resources/mapper/ 하위 모든 xml)
  mapper-locations:
    - classpath:mapper/**/*.xml
    - classpath:mapper/*.xml
  configuration:
    # ★핵심: DB의 snake_case(customer_id) 컬럼을 자바의 camelCase(customerId) 필드에 자동 매핑!
    map-underscore-to-camel-case: true
  # XML에서 parameterType이나 resultType을 패키지 전체 경로 대신 클래스명만 쓸 수 있게 별칭 패키지 지정
  type-aliases-package: com.korai.study03.domain.*

# Swagger 접속 경로 커스텀
# 기본 주소 대신 간결하게 http://localhost:8080/doc 로 접속 가능하게 변경
springdoc:
  swagger-ui:
    path: /doc
```

---

<a id="part2"></a>
## 🏗️ 2부. 3-Tier 아키텍처 & 6단계 구현 표준 공식

스프링 부트 실무 개발은 **"가장 안쪽(DB)부터 바깥쪽(Controller/웹)"**으로 나오는 **6단계 순서**로 구현해야 의존성이 꼬이지 않고 컴파일 에러 없이 완성할 수 있습니다.

<img src="architecture_guide.jpg" alt="Spring Boot REST API 데이터 흐름 및 6단계 개발 로드맵" width="100%">

### 🔄 데이터 라이프사이클 (순환 흐름도)

```mermaid
sequenceDiagram
    autonumber
    actor Client as 클라이언트 (Swagger/JSON)
    participant C as Controller (접수 창구)
    participant S as Service (핵심 로직)
    participant M as Mapper & XML (DB 창구)
    participant DB as MySQL DB (테이블)

    Client->>C: 1. HTTP 요청 (POST/GET) 전송
    Note over C: @RequestBody (JSON 본문) 또는<br/>@PathVariable (URL 경로 ID)
    C->>S: 2. 비즈니스 로직 호출 (DTO 또는 ID 전달)
    Note over S: DTO ➔ Entity 변환 (생성 시)<br/>비즈니스 검증 및 데이터 가공
    S->>M: 3. Mapper SQL 메서드 호출
    M->>DB: 4. SQL 쿼리 실행 (INSERT, SELECT)
    DB-->>M: 5. 실행 결과 반환 (auto_increment PK 또는 레코드)
    Note over M,S: useGeneratedKeys 덕분에<br/>Entity 객체에 발급된 ID가 채워짐!
    Note over S: Entity ➔ Response DTO 변환
    S-->>C: 6. 포장된 Response DTO 반환
    C-->>Client: 7. 최종 JSON 직렬화 응답 (200 OK)
```

---

### 📋 6단계 구현 공식 (어디에 무엇을 만들어야 하는가?)

```
[Step 1. Entity] ➔ [Step 2. Request DTO] ➔ [Step 3. Mapper/XML] ➔ [Step 4. Service] ➔ [Step 5. Response DTO] ➔ [Step 6. Controller]
  (DB 원본 뼈대)        (입력 포장 상자)         (SQL & 키 수령)        (핵심 요리/로직)          (출력 포장 상자)          (접수 창구/URL)
```

---

<a id="part3"></a>
## 🌳 3부. 패키지별 클래스 구성 및 코드 작동 원리 상세 분석

현재 인텔리제이의 `study03` 패키지 구조 그대로 각 클래스가 무슨 일을 하고 코드가 어떻게 돌아가는지 세세하게 분석합니다.

```text
📁 study03/src/main/java/com/korai/study03/
├── 📄 Study03Application.java
└── 📁 domain/
    ├── 📁 customer/        (고객 도메인 - 등록 C)
    ├── 📁 restaurant/      (식당 도메인 - 등록 C)
    ├── 📁 customerCoupon/  (고객 쿠폰 도메인 - 조회 R)
    └── 📁 coupon/          (쿠폰 마스터 도메인 - 등록 C, Service·Controller 미구현)
```

---

### 🗂️ 1. 고객 도메인 (`domain/customer/`)

#### ① `entity/Customer.java` (DB 원본 엔티티)
* **역할**: MySQL의 `customers` 테이블과 1:1로 매핑되는 자바 원본 뼈대입니다.
* **작동 원리**:
  * `@Data`, `@NoArgsConstructor`, `@AllArgsConstructor`: MyBatis가 DB에서 레코드를 가져와 객체를 만들 때 필요한 기본 생성자와 Getter/Setter를 지원합니다.
  * `customerId`: DB의 `customer_id` PK와 매핑됩니다.
  * `toCustomerResponse()`: DB 저장이 끝난 후 발급된 `customerId`를 포함하여 응답 DTO(`CustomerResponse`) 객체로 변환하여 리턴합니다.

#### ② `dto/CustomerCreateRequest.java` (요청 DTO)
* **역할**: 클라이언트(Swagger/웹)가 POST 요청 시 JSON 본문에 실어 보내는 데이터만 담는 포장 상자입니다.
* **작동 원리**:
  * 아직 등록 전이므로 DB가 발급해 줄 `customerId`는 필드에 없습니다.
  * `toCustomer()`: 클라이언트가 보낸 값에 `customerId = 0`과 `joinedAt = LocalDateTime.now()`를 조합하여 완벽한 `Customer` 엔티티 객체로 조립해 줍니다.

#### ③ `dto/CustomerResponse.java` (응답 DTO)
* **역할**: DB 저장이 완료된 후 클라이언트에게 200 OK와 함께 돌려줄 응답 포장 상자입니다.
* **작동 원리**:
  * DB `auto_increment`로 발급된 진짜 ID 번호(`id`)를 담아서 반환하며, 클라이언트 화면에 보여줄 데이터만 깔끔하게 전달합니다.

#### ④ `mapper/CustomerMapper.java` & `resources/mapper/customer-mapper.xml`
* **역할**: DB와 직접 대화하여 SQL을 실행하는 영속성 계층입니다.
* **작동 원리**:
  * `CustomerMapper`: `@Mapper` 어노테이션이 붙어 스프링이 구현체를 자동 생성합니다.
  * `customer-mapper.xml`:
    ```xml
    <insert id="insert" useGeneratedKeys="true" keyProperty="customerId" parameterType="com.korai.study03.domain.customer.entity.Customer">
        insert into customers
        values (default, #{name}, #{phone}, #{email}, #{birthDate}, #{district}, #{address}, #{grade}, #{marketingAgreed}, #{joinedAt})
    </insert>
    ```
    * `useGeneratedKeys="true"`: MySQL이 채번한 auto_increment 번호를 가져오겠다는 선언입니다.
    * `keyProperty="customerId"`: 가져온 번호를 전달된 `Customer` 객체의 `customerId` 변수에 즉시 채워줍니다.

#### ⑤ `service/CustomerService.java` (비즈니스 로직)
* **역할**: 실제 등록 로직을 수행하는 주방장입니다.
* **작동 원리**:
  ```java
  public CustomerResponse create(CustomerCreateRequest request){
      Customer customer = request.toCustomer(); // 1. DTO -> Entity 변환 (ID=0)
      customerMapper.insert(customer);          // 2. DB 저장 (customer 변수에 발급된 ID가 채워짐!)
      return customer.toCustomerResponse();     // 3. Entity -> Response DTO 변환 후 리턴
  }
  ```

#### ⑥ `controller/CustomerController.java` (웹 요청 접수처)
* **역할**: 외부 웹 요청을 가장 먼저 받아 서비스로 연결해 주는 문지기입니다.
* **작동 원리**:
  * `@RequestMapping("/api/customers")`: 공통 URL 지정
  * `@PostMapping`: POST 방식으로 들어온 요청을 처리
  * `@RequestBody CustomerCreateRequest request`: HTTP 요청 본문(Body)에 담긴 JSON을 자바 객체로 변환하여 수신
  * `customerService.create(request)`를 호출하고, 완성된 `CustomerResponse`를 반환하면 스프링이 JSON으로 직렬화하여 클라이언트에 200 OK 응답합니다.

---

### 🗂️ 2. 식당 도메인 (`domain/restaurant/`)

#### 클래스 구성 & 작동 원리
* `Restaurant.java`: `restaurantId`, `openTime`, `closeTime`, `openedAt`, `isOpen` 등 식당 기본 정보 엔티티
* `RestaurantCreateRequest.java`: 식당 등록 요청 DTO (`toRestaurant()` 변환 메서드 포함)
* `RestaurantResponse.java`: 식당 등록 응답 DTO
* `RestaurantMapper.java` & `restaurant-mapper.xml`: `insert into restaurants values (...)` 쿼리 실행
* `RestaurantService.java`: DTO ➔ Entity 변환 ➔ INSERT ➔ Response DTO 변환 처리
* `RestaurantController.java`: `POST /api/restaurants` 엔드포인트를 열어 등록 처리

---

### 🗂️ 3. 고객 쿠폰 도메인 (`domain/customerCoupon/`) - [조회 R]

#### 클래스 구성 & 작동 원리
* `CustomerCoupon.java`: `customerCouponId`, `customerId`, `couponId`, `issuedAt`, `expiresAt`, `usedOrderId` 필드를 가진 엔티티
* `CustomerCouponResponse.java`: 쿠폰 조회 결과를 담는 응답 DTO
* `CustomerCouponMapper.java`:
  * `List<CustomerCoupon> findAll(@Param("customerId") int customerId);`
  * `CustomerCoupon findById(@Param("customerCouponId") int customerCouponId);`
* `customer-coupon-mapper.xml`:
  * `<select id="findAll">` : `where customer_id = #{customerId}` 조건으로 해당 고객의 모든 쿠폰 조회
  * `<select id="findById">` : `where customer_coupon_id = #{customerCouponId}` 조건으로 단건 조회
* `CustomerCouponService.java`:
  * **전체 목록 조회**:
    ```java
    public List<CustomerCouponResponse> getAll(int customerId){
        return customerCouponMapper.findAll(customerId)
                .stream()
                .map(CustomerCoupon::toCustomerCouponResponse) // 메서드 참조(::)로 DTO 변환
                .toList();
    }
    ```
  * **단건 조회**:
    ```java
    public CustomerCouponResponse getId(int customerCouponId){
        CustomerCoupon coupon = customerCouponMapper.findById(customerCouponId);
        if (coupon == null) return null;
        return coupon.toCustomerCouponResponse();
    }
    ```
* `CustomerCouponController.java`:
  * `GET /api/customers/{customerId}/coupons` ➔ `getAll(@PathVariable int customerId)`
  * `GET /api/customers/{customerId}/coupons/{customerCouponId}` ➔ `getId(@PathVariable int customerCouponId)`

---

### 🗂️ 4. 쿠폰 마스터 도메인 (`domain/coupon/`) - [신규 등록 C · 구현 중]

#### 클래스 구성 & 작동 원리
* `Coupon.java`: `id`, `code`, `name`, `discountType`, `discountValue`, `maxDiscount`, `minOrderAmount`, `validDays`, `isActive`, `createdAt` 엔티티
* `CouponCreateRequest.java`: 신규 쿠폰 템플릿 등록 DTO (`toCoupon()` 변환 메서드 포함)
* `CouponResponse.java`: 쿠폰 등록 결과 응답 DTO
* `CouponMapper.java` & `coupon-mapper.xml`: `insert into coupons values (...)` 쿼리 실행
* `CouponService.java`: 아직 빈 클래스
* `CouponController.java`: 공통 주소 `/api/coupons`만 지정된 빈 클래스. 지금 호출하면 **404**이며, customer 도메인을 참고해 완성해 볼 연습 과제

---

<a id="part4"></a>
## ❓ 4부. 실습하며 질문했던 핵심 개념 총정리 (Q&A)

### Q1. `@RequestBody`는 왜 들어가며, JSON 말고 다른 데이터는 어떻게 받나요?
* **이유**: 클라이언트(React, Vue, 모바일 앱 등)는 데이터를 HTTP 본문(Body)에 **JSON 글자** 형태로 실어 보냅니다. 스프링에게 **"본문에 들어있는 JSON을 읽어서 자바 DTO 객체로 변환해 줘!"** 라고 지시하는 어노테이션이 바로 `@RequestBody`입니다.
* **JSON이 아닐 때 사용하는 어노테이션 비교**:
  * **`@RequestBody`**: HTTP Body의 JSON 데이터 (REST API, 프론트엔드 전송)
  * **`@RequestParam`**: 주소창 뒤 물음표 쿼리스트링 (`?category=한식&page=1`) ➔ 검색, 필터링, 페이징
  * **`@PathVariable`**: URL 주소 경로 자체에 포함된 고유 ID (`/api/customers/15`) ➔ 단건 조회/삭제
  * **`@ModelAttribute`**: HTML `<form>` 전송 및 파일 업로드 (`multipart/form-data`)

---

### Q2. `CreateRequest`에는 왜 `int id`를 명시하지 않나요?
* **이유**: 신규 등록(Create) 시점에는 **아직 ID가 세상에 존재하지 않기 때문**입니다.
* 은행에서 통장을 신규 개설할 때 신청서에 이름과 전화번호는 적지만 "계좌번호"는 비워두는 것과 같습니다. 계좌번호는 전산(DB)이 `auto_increment`로 발급해 주는 번호이므로, 손님이 보낼 필요가 없어 `CreateRequest`에서는 제외합니다. (발급된 ID는 `Response`에만 포함됩니다.)

---

### Q3. `::` (이중 콜론)은 무엇인가요?
* **정의**: 자바 8에서 도입된 **"메서드 참조 (Method Reference)"** 문법입니다.
* **역할**: 람다식(`->`)을 더 짧고 간결하게 쓰기 위한 문법적 단축키입니다.
  * **람다식**: `list.stream().map(c -> c.toCustomerResponse()).toList();`
  * **메서드 참조**: `list.stream().map(Customer::toCustomerResponse).toList();`
  * 의미: *"Customer 클래스에 있는 `toCustomerResponse` 메서드를 그대로 실행해서 변환해라!"*

---

### Q4. `Param`과 `PathVariable`의 차이는 무엇인가요?
* **`@PathVariable` (스프링 컨트롤러)**: URL 경로 자체에 들어있는 값 (`/api/customers/{customerId}`)
* **`@RequestParam` (스프링 컨트롤러)**: 주소창 뒤의 물음표 쿼리스트링 (`/api/customers?grade=VIP`)
* **`@Param` (MyBatis 매퍼)**: 자바 매퍼 인터페이스의 파라미터를 **XML SQL의 `#{...}`로 연결해 주는 이름표**

---

### Q5. 변환 메서드(`toEntity`, `toResponse`)는 왜 만드나요?
* **이유**: 클라이언트가 보낸 **신청서(`Request DTO`)**와 DB에 들어가는 **원본(`Entity`)**, 그리고 클라이언트에게 줄 **영수증(`Response DTO`)**은 서로 생김새(필드 구성)가 다릅니다.
* 변환 메서드가 없으면 Service에서 매번 수십 줄의 Getter/Setter 노가다 코드를 작성해야 하지만, 변환 메서드를 DTO와 Entity 안에 만들어 두면 Service 코드가 단 3줄로 깔끔해집니다:
  ```java
  Coupon coupon = request.toCoupon();       // 1. DTO -> Entity 변환
  couponMapper.insert(coupon);              // 2. DB 저장
  return coupon.toCouponResponse();         // 3. Entity -> Response DTO 변환 후 리턴
  ```

---

### Q6. 컴포넌트(Component) vs 엔티티(Entity) / 데이터 객체는 왜 다를까요? (★필독!)
메모장에 기록해둔 가장 중요한 스프링의 핵심 원칙입니다:
* **컴포넌트 (`@Component`, `@Controller`, `@Service`, `@Repository`)**:
  * **역할**: **"자동 조립(DI)될 수 있는 일꾼들"**
  * **생명주기**: **싱글톤(Singleton)**으로 동작합니다. 스프링 서버가 켜질 때 딱 1개만 만들어져서 메모리에 계속 상주하며 여러 사람의 요청을 처리합니다.
  * **절대 금지**: 상태(개인 데이터)를 필드에 저장하면 다른 사용자 요청과 엉켜 대형 사고가 납니다!
* **엔티티(`Entity`) 또는 DTO(`Request/Response`) 데이터 객체**:
  * **역할**: 데이터베이스의 레코드나 손님이 보낸 데이터 그 자체를 담는 **"데이터 바구니"**
  * **생명주기**: 필요할 때마다 개발자가 **`new`** 로 직접 생성해서 쓰고 버립니다 (`toCustomer()` 등).
  * **★절대 금지 규칙**: **엔티티나 DTO에는 절대로 `@Component` 같은 컴포넌트 어노테이션을 달면 안 됩니다!**
    * 이유: 데이터 객체는 요청마다 값이 다르고 계속 새로 만들어져야 하는데, 컴포넌트를 붙여버리면 스프링이 싱글톤으로 딱 1개만 만들어서 모든 사람의 데이터가 하나로 덮어씌워지는 치명적인 버그가 발생합니다!

---

### Q7. Swagger 기본 주소와 커스텀 주소는 왜 다른가요?
* **기본 임시 사이트 주소**: `http://localhost:8080/swagger-ui/index.html`
  * 백엔드 개발자가 API를 만들고 프론트엔드 개발자에게 명세서로 전달하기 위해 제공되는 테스트 페이지입니다.
* **커스텀 주소**: `application.yaml`에 `springdoc.swagger-ui.path: /doc` 한 줄을 설정해두면:
  * 외우기 힘든 긴 주소 대신 **`http://localhost:8080/doc`** 로 간편하게 바로 접속할 수 있습니다!

---

<a id="q8"></a>
### Q8. 왜 Swagger나 JSON에서 `open` 변수가 사라지거나 충돌이 났을까요?
* **이유**: 자바와 롬복(Lombok)은 `boolean` 타입의 Getter를 만들 때 `getIsOpen()`이 아니라 **앞의 `is`를 뗀 `isOpen()`** 형태로 만듭니다.
* 그 결과 `LocalTime open;` (영업시간)과 `boolean isOpen;` (영업여부) 둘 다 JSON 변환기(Jackson)가 볼 때는 똑같이 `"open"`이라는 이름으로 해석하여 서로 덮어씌워지는 충돌이 발생한 것입니다.
* **해결**: `boolean opened;` 처럼 이름을 명확히 분리하거나, `@JsonProperty("isOpen")`을 붙여 해결합니다.
* **지금 코드에서는**: 영업시간 필드가 `openTime`으로 바뀌어 충돌은 없습니다. 하지만 `isOpen`의 JSON 이름은 여전히 `open`이라서, 프론트가 `{"isOpen": true}`를 보내면 오류 없이 무시되고 `false`가 저장됩니다. `{"open": true}`로 보내야 합니다.

---

<a id="part5"></a>
## 🧠 5부. 스프링 핵심 원리: IoC, DI, 멀티스레드 완벽 정복

스프링 부트가 내부적으로 어떻게 작동하고 왜 이렇게 설계되었는지를 이해하는 가장 중요한 핵심 이론입니다.

### 1. 🔄 IoC (Inversion of Control, 제어의 역전)
* **한 줄 정의**: **"내가 직접 객체를 `new` 하지 않고, 스프링(IoC 컨테이너)이 객체의 생성과 생명주기를 대신 관리하는 것!"**
* **Before vs After 비교**:
  * ❌ **기존 자바 (개발자가 제어)**:
    ```java
    public class CustomerController {
        // 개발자가 직접 new로 생성 -> 결합도가 높아져 코드 수정이 어려움
        private CustomerService customerService = new CustomerService();
    }
    ```
  * ⭕ **스프링 IoC (스프링이 제어)**:
    ```java
    @RestController
    public class CustomerController {
        // 객체 생성 주도권이 스프링에 있음! 선언만 해두면 스프링이 주입해줌
        @Autowired
        private CustomerService customerService;
    }
    ```

---

### 2. 💉 DI (Dependency Injection, 의존성 주입)
* **한 줄 정의**: **"IoC를 실제로 구현하는 방법으로, 스프링이 미리 만들어둔 객체(Bean)를 필요한 곳에 쏙 꽂아주는 것!"**
* **종속성 주입 다이어그램**:

```mermaid
graph TD
    Container["<b>Spring IoC Container</b><br/>(객체 보관소)"]
    ServiceBean["<b>CustomerService Bean</b><br/>(미리 생성된 싱글톤 객체)"]
    MapperBean["<b>CustomerMapper Bean</b><br/>(MyBatis 구현체)"]
    
    Controller["<b>CustomerController</b><br/>(@RestController)"]
    Service["<b>CustomerService</b><br/>(@Service)"]
    
    Container -->|1. 싱글톤 관리| ServiceBean
    Container -->|2. 싱글톤 관리| MapperBean
    
    ServiceBean -.->|"@Autowired 주입 (DI)"| Controller
    MapperBean -.->|"@Autowired 주입 (DI)"| Service
    
    classDef container fill:#1e293b,stroke:#38bdf8,stroke-width:2px,color:#ffffff;
    classDef bean fill:#065f46,stroke:#34d399,stroke-width:2px,color:#ffffff;
    classDef target fill:#1e1b4b,stroke:#818cf8,stroke-width:2px,color:#ffffff;
    
    class Container container;
    class ServiceBean,MapperBean bean;
    class Controller,Service target;
```

* **의존성 주입의 3가지 방식**:
  1. **필드 주입 (`@Autowired`)**: 간편하지만 테스트와 변경이 어려움
  2. **생성자 주입 (★실무 권장)**: 생성자를 통해 객체를 주입받아 불변성(`final`) 보장
  3. **Lombok `@RequiredArgsConstructor`**: `private final XxxService service;` 로 생성자 주입 자동 완성

---

### 3. 🧵 멀티스레드(Multi-Thread) 동작 구조 & 싱글톤의 절대 규칙
스프링 부트는 수천 명의 사용자가 동시에 요청을 보낼 때 **어떻게 처리할까요?**

```mermaid
sequenceDiagram
    autonumber
    actor U1 as 사용자 1 (요청 A)
    actor U2 as 사용자 2 (요청 B)
    actor U3 as 사용자 3 (요청 C)
    participant Tomcat as Tomcat Thread Pool<br/>(스레드 풀: 기본 200개)
    participant Singleton as CustomerService<br/>(스프링 싱글톤 객체: 단 1개!)

    U1->>Tomcat: HTTP GET 요청 1
    Tomcat->>Singleton: [Thread 1] 할당되어 메서드 실행
    U2->>Tomcat: HTTP POST 요청 2
    Tomcat->>Singleton: [Thread 2] 할당되어 메서드 실행
    U3->>Tomcat: HTTP GET 요청 3
    Tomcat->>Singleton: [Thread 3] 할당되어 메서드 실행
```

* **작동 원리**:
  1. **스레드 풀 (Tomcat Thread Pool)**:
     * 스프링 부트 내장 톰캣은 스레드를 풀(Pool)에 보관해 두고 재사용합니다. 기본값은 대기 스레드 10개이며, 요청이 몰리면 최대 200개까지 늘어납니다.
     * 손님이 들어오면 놀고 있는 스레드를 하나 배정해서 컨트롤러와 서비스를 실행시킵니다.
  2. **싱글톤(Singleton) 객체 공유**:
     * `CustomerController`, `CustomerService` 같은 일꾼 객체는 **메모리에 단 1개만 생성**되어 모든 스레드가 공유합니다.
  3. **★절대 규칙: 공유 필드(인스턴스 변수)에 개인 데이터를 저장하지 말 것!**:
     ```java
     @Service
     public class CustomerService {
         // ❌ 절대 금지! 모든 스레드가 이 변수를 공유해서 덮어씌워짐 (데이터 오염 발생)
         private String currentUserName; 
         
         // ⭕ 올바른 방법: 메서드 안의 지역 변수나 DTO로 넘겨야 스레드별 독립 메모리(스택)를 씀
         public void doSomething(CustomerCreateRequest request) {
             String name = request.getName(); // Thread 안전!
         }
     }
     ```

---

<a id="part6"></a>
## 🏛️ 6부. @Component 계층 구조와 IoC 컨테이너 (Bean 등록 원리)

스프링 프레임워크의 가장 핵심이 되는 **`@Component` 패밀리 어노테이션**들과 **IoC 컨테이너의 스캔 및 등록 원리**입니다.

### 1. 🌳 @Component 상속/포함 관계 (어노테이션 계층도)

스프링에서 사용되는 `@Controller`, `@RestController`, `@Service`, `@Repository`, `@Configuration`은 모두 내부를 뜯어보면 **`@Component`를 포함**하고 있습니다. (자바의 `extends` 상속이 아니라 어노테이션 위에 어노테이션을 붙인 **메타 어노테이션** 구조입니다.)

> MyBatis의 `@Mapper`는 예외입니다. `@Component`를 포함하지 않으며, MyBatis 스타터가 따로 찾아서 구현체를 Bean으로 등록합니다. 그림에서는 같은 DB 계층이라 함께 표시했습니다.

```mermaid
graph TD
    Component["<b>@Component</b><br/>(스프링 Bean 등록의 최상위 메타 어노테이션)"]
    
    Controller["<b>@Controller / @RestController</b><br/>(Presentation Layer / 웹 요청 접수)"]
    Service["<b>@Service</b><br/>(Business Layer / 비즈니스 로직)"]
    Repository["<b>@Repository / @Mapper</b><br/>(Data Access Layer / DB 영속성)"]
    Config["<b>@Configuration</b><br/>(Config Layer / 스프링 환경설정 및 수동 Bean 등록)"]

    Component --> Controller
    Component --> Service
    Component --> Repository
    Component --> Config

    classDef comp fill:#1e293b,stroke:#38bdf8,stroke-width:3px,color:#ffffff;
    classDef sub fill:#065f46,stroke:#34d399,stroke-width:2px,color:#ffffff;
    
    class Component comp;
    class Controller,Service,Repository,Config sub;
```

---

### 2. 📋 계층별 @Component 파생 어노테이션 비교표

| 어노테이션 | 적용 계층 | 주요 역할 및 기능 | 왜 `@Component` 대신 특화 어노테이션을 쓸까? |
| :--- | :---: | :--- | :--- |
| **`@Controller`** | **Presentation** | • 웹 클라이언트(브라우저)의 HTTP 요청 접수<br>• 기본적으로 View(화면 경로)를 리턴 | • 스프링 MVC 프레임워크가 웹 컨트롤러로 특수 인식하여 URL 매핑(`@GetMapping` 등)을 활성화 |
| **`@RestController`** | **Presentation** | • **`@Controller + @ResponseBody`**<br>• 모든 메서드가 화면이 아닌 순수 JSON 데이터 응답 | • RESTful API 전용 컨트롤러임을 명시하고 코드를 극적으로 단축 |
| **`@Service`** | **Business** | • 핵심 비즈니스 로직(업무 규칙) 수행<br>• 트랜잭션 관리(`@Transactional`), DTO ↔ Entity 변환 | • 비즈니스 계층임을 명시하여 개발자 간 협업 가독성 증대 및 AOP 적용 용이 |
| **`@Repository`** | **Data Access** | • DB와 직접 연결되어 데이터 저장/조회<br>• JPA EntityManager 또는 JDBC 처리 | • DB 접근 중 발생하는 **SQL 예외를 스프링의 통일된 DataAccessException으로 자동 변환(Exception Translation)**해줌 |
| **`@Mapper`** | **Data Access** | • **MyBatis 전용** 데이터베이스 접근 인터페이스<br>• XML 쿼리문과 자바 메서드 자동 바인딩 | • MyBatis 라이브러리가 프록시 구현체를 생성하여 IoC 컨테이너에 자동 Bean 등록 |
| **`@Configuration`** | **Configuration** | • 스프링 설정 정보를 정의하는 클래스<br>• 내부에 `@Bean` 메서드를 두어 외부 라이브러리 수동 등록 | • 싱글톤 보장(CGLIB 프록시 적용)을 통해 여러 번 호출해도 단 1개의 객체만 반환하도록 보장 |

---

### 3. 🏭 IoC 컨테이너(IoC Container)의 Bean 등록 및 스캔 동작 과정

스프링 부트 애플리케이션이 켜질 때(`main()` 실행 시) 어떤 일이 일어날까요?

```mermaid
sequenceDiagram
    autonumber
    actor Boot as SpringBootApplication 실행
    participant Scanner as @ComponentScan
    participant Container as ApplicationContext (IoC 컨테이너)
    participant Memory as JVM 메모리 (Singleton Heap)

    Boot->>Scanner: 1. 패키지 탐색 시작 (Component Scan)
    Note over Scanner: 메인 클래스가 있는 패키지 및<br/>하위 폴더를 모조리 뒤짐
    Scanner->>Container: 2. @Component 붙은 클래스 발견!<br/>(@Controller, @Service, @Repository 등)
    Container->>Memory: 3. Reflection으로 객체를 딱 1개씩 생성 (new)
    Note over Memory: 생성된 객체들을<br/>'Spring Bean'으로 저장소에 보관
    Container->>Container: 4. @Autowired 탐색 후 의존성 자동 주입 (DI)
    Note over Container: Controller ➔ Service ➔ Mapper<br/>조립 완료!
```

1. **`@ComponentScan` (자동 탐색)**:
   * `@SpringBootApplication` 안에는 `@ComponentScan`이 내장되어 있습니다.
   * 메인 클래스(`Study03Application`)가 위치한 패키지와 그 하위 폴더들을 전부 스캔하여 `@Component`, `@Controller`, `@Service`, `@Repository`가 붙은 클래스를 찾아냅니다.
2. **Bean 생성 & 보관 (ApplicationContext)**:
   * 스프링의 **IoC 컨테이너(`ApplicationContext`)**가 해당 클래스들을 리플렉션 기술로 인스턴스화(`new`)하여 **싱글톤(Singleton)**으로 보관합니다.
3. **DI 주입**:
   * 각 객체의 `@Autowired` 위치를 확인하고 필요한 Bean을 컨테이너에서 꺼내 쏙 꽂아줍니다.

---

<a id="part7"></a>
## 🚨 7부. 실습 중 자주 겪는 4대 에러 & 해결 체크리스트

1. **`NullPointerException` (컨트롤러에서 서비스 호출 시)**
   * **원인**: 컨트롤러에 `@Autowired private XxxService xxxService;` 주입이 누락되어 변수가 `null`인 상태로 메서드를 호출함
   * **해결**: `@Autowired` 어노테이션을 붙여 스프링이 객체를 주입하게 함

2. **`ReflectionException: There is no getter for property 'xxx'...`**
   * **원인**: XML의 `#{변수명}`과 엔티티 클래스의 필드명이 철자 하나라도 불일치함 (예: `birthDay` vs `birthDate`)
   * **해결**: XML 변수명과 엔티티 변수명을 대소문자까지 동일하게 맞춤

3. **`Cannot instantiate class...` (MyBatis SELECT 시 500 에러)**
   * **원인**: MyBatis가 쿼리 결과를 객체로 만들 때 사용하는 **기본 생성자**가 엔티티 클래스에 없음
   * **해결**: 엔티티 클래스 위에 **`@NoArgsConstructor`** 추가

4. **INSERT 후 자바 객체의 ID가 여전히 0인 현상**
   * **원인 1**: XML에 `useGeneratedKeys="true" keyProperty="id"` 설정 누락
   * **원인 2**: 서비스에서 `mapper.insert(request.toEntity())` 처럼 매퍼에 새 객체를 넘겨버려 이미 만든 변수에 ID가 채워지지 않음
   * **해결**: 미리 선언한 `Coupon coupon = request.toCoupon();` 변수를 그대로 `mapper.insert(coupon);` 에 전달

---

<a id="part8"></a>
## 🆕 8부. `study05` 심화 실습 — React 연동 · `.env` 보안 · 페이징 · 어노테이션 총정리

> **학습 일자**: `2026-12-21 ~ 2026-12-22`  
> **프로젝트**: `study05` (Gradle · Spring Boot 4.2 · MyBatis 4.1 · MySQL · Swagger UI · React `axios` 연동)

### 1. 📸 IntelliJ Spring Boot + MySQL + MyBatis 단계별 캡쳐 세팅 가이드 (Step 1 ~ Step 6)

#### Step 1. 인텔리제이 `Database` 탭에서 MySQL 연결하기
<img src="docs/study05/step1_db_connect.png" alt="Step 1. 인텔리제이 Database 탭에서 MySQL 연결하기" width="100%">

1. 인텔리제이 오른쪽 **`Database` 탭(원통 아이콘) → `+` → `Data Source` → `MySQL`** 클릭
2. 접속 정보 입력: 호스트 `<DB_서버_주소>` *(로컬은 `localhost`)*, 포트 `3306`, 사용자 `<DB_사용자명>`, 데이터베이스 `st01_api_study`
3. **`테스트 연결(Test Connection)`** → 초록색 **성공** 확인 후 **`확인`** 클릭

---

#### Step 2. `.gitignore` 등록 & `.env` 환경변수 파일 생성 (DB 비밀번호 보안)
<img src="docs/study05/step2_gitignore_env.png" alt="Step 2. .gitignore 등록 및 .env 파일 생성" width="100%">

`study03`에서는 `application.yaml`에 DB 비밀번호를 직접 적었지만, 실무에서는 **GitHub에 비밀번호가 노출되면 치명적인 보안 사고**가 발생합니다. `study05`에서는 `.env`로 접속 정보를 분리했습니다.

1. **`.gitignore` 맨 첫 줄에 `.env` 먼저 등록** (Git 업로드 원천 차단)
2. 프로젝트 루트(`study05/.env`)에 접속 정보 작성:
   ```properties
   DB_HOST = <DB_서버_주소>
   DB_PORT = 3306
   DB_USERNAME = <DB_사용자명>
   DB_PASSWORD = <실제_DB_비밀번호>
   ```

> 🔒 **캡처 이미지에서 노란색으로 가린 칸에 넣을 값**
>
> | 이미지의 표시 | `.env` 항목 | 넣을 값 | 예시 |
> | :--- | :--- | :--- | :--- |
> | `DB 서버 주소` | `DB_HOST` | MySQL이 실행 중인 컴퓨터의 IP나 도메인 | 내 컴퓨터면 `localhost` |
> | (가리지 않음) | `DB_PORT` | MySQL 포트 번호 | `3306` (기본값) |
> | `계정명` | `DB_USERNAME` | MySQL 로그인 아이디 | `my_user` |
> | `••••••` | `DB_PASSWORD` | 위 계정의 비밀번호 | 직접 정한 비밀번호 |
>
> 실제 값은 `.env`에만 적고, README나 캡처 이미지에는 남기지 않습니다.

---

#### Step 3. `build.gradle`에서 스타터 추가 (`MySQL Driver` & `MyBatis`)
<img src="docs/study05/step3_build_gradle.png" alt="Step 3. build.gradle에서 스타터 추가" width="100%">

1. `build.gradle`의 `dependencies {` 옆 **`스타터 추가...`** 클릭 → `mysql` 검색 → **`MySQL Driver`** 체크 → **`확인`**
2. MyBatis 스타터(`org.mybatis.spring.boot:mybatis-spring-boot-starter:4.1.0`)도 추가 후, 오른쪽 위 **코끼리 새로고침(🐘🔄)** 또는 **`⌘ + ⇧ + I`**로 Gradle 동기화 필수!

---

#### Step 4. `application.yaml` — DB · MyBatis · 로그 설정
<img src="docs/study05/step4_application_yaml.png" alt="Step 4. application.yaml 설정" width="100%">

```yaml
spring:
  config:
    import:
      - optional:file:.env[.properties]
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://${DB_HOST}:${DB_PORT}/st01_api_study
    username: ${DB_USERNAME}
    password: ${DB_PASSWORD}
    hikari:
      maximum-pool-size: 5

mybatis:
  mapper-locations:
    - classpath:/mapper/**/*.xml
  type-aliases-package: com.korai.study05.domain.*.entity
  configuration:
    map-underscore-to-camel-case: true
    jdbc-type-for-null: 'NULL'

logging:
  level:
    com.korai.study05.domain: debug
```
> **⚠️ YAML 필수 주의사항**
> * `mybatis:`는 반드시 `spring:`과 같은 **맨 왼쪽(들여쓰기 0칸)**에 두어야 자동완성과 설정이 정상 동작합니다.
> * `-` 뒤와 `:` 뒤에는 **반드시 한 칸 띄어쓰기**가 필요합니다.
> * `jdbc-type-for-null: 'NULL'`처럼 따옴표로 감싸야 YAML이 빈 값(`null`)이 아닌 MyBatis의 `JdbcType.NULL`로 인식합니다.

---

#### Step 5. `resources/mapper` 디렉터리 생성 & `users.xml` 작성
<img src="docs/study05/step5_mapper_xml.png" alt="Step 5. resources/mapper 디렉터리 생성 및 users.xml 작성" width="100%">

1. `src/main/resources` 우클릭 → **`New` → `Directory`** → `mapper` 입력 *(⚠️ `File`이 아니라 반드시 **`Directory`**!)*
2. `mapper` 폴더 안에 `users.xml` (및 `posts.xml`) 생성 후 `namespace`, `useGeneratedKeys="true"`, `keyProperty`, `#{...}` 작성

---

#### Step 6. `UserMapper` · `UserService` · `UserController` 연결
<img src="docs/study05/step6_java_layers.png" alt="Step 6. UserMapper, UserService, UserController 연결" width="100%">

---

### 2. 📦 도메인 패키지 5계층 역할 정리 (`controller / dto / entity / mapper / service`)

```text
[프론트(React)] ⇄ Controller(입구) ⇄ Service(로직) ⇄ Mapper(DB통로) ⇄ [MySQL DB]
※ 프론트 ↔ 백엔드 이동 시에는 DTO, DB ↔ 백엔드 이동 시에는 Entity 사용
```

| 패키지 | 비유 | 역할 및 핵심 포인트 |
| :--- | :---: | :--- |
| **`controller`** | 카운터 직원 | 프론트엔드(React, Swagger)의 HTTP 요청(`@GetMapping`, `@PostMapping` 등)을 가장 먼저 받아 `Service`에 넘기고, 결과를 `ResponseEntity` / `ApiResponse`로 포장해 반환. DB 직접 접근이나 복잡한 계산은 하지 않음 |
| **`dto`** | 주문서 / 쟁반 | 계층 간(프론트 ↔ 백엔드) 데이터를 안전하게 주고받는 객체. **요청(`Req`)**과 **응답(`Resp`)**으로 명확히 구분 (`CreateUserReq` / `UserResp`, `CreatePostReq` / `PostResp`). 응답 DTO에서는 비밀번호 등 민감 정보를 제외 |
| **`entity`** | 원재료 | MySQL 테이블의 컬럼과 1:1로 매핑되는 순수 데이터 객체(`User`, `Post`). DB 저장/조회 시에만 사용하며, 외부 응답 시에는 내부의 `toUserResp()`, `toPostResp()` 메서드로 DTO로 변환 |
| **`mapper`** | 창고지기 | `@Mapper`가 붙은 인터페이스로 `resources/mapper/*.xml`의 SQL 쿼리와 1:1 연결. Java 메서드만 호출하면 MyBatis가 실제 SQL(`INSERT`, `SELECT`)을 실행해 결과 반환 |
| **`service`** | 주방장 | `Controller`와 `Mapper` 사이에서 핵심 비즈니스 로직 수행. DTO ↔ Entity 변환, 페이징 `offset` 계산, 여러 Mapper 조합(`findUsers` + `countUsers` → `PageResponse` 포장) 담당 |

---

### 3. 🔄 프론트 `POST` 요청 처리 흐름 (React → MySQL)

```text
[React POST 요청] → @RequestBody(CreateUserReq 자동 생성) → Controller → Service → Mapper → [MySQL]
```

1. **프론트 (React · `Pt04.jsx`)**: 지정된 주소(`POST /api/users` 또는 `POST /api/posts`)로 JSON 데이터 전송
2. **Spring (`@RequestBody`)**: 요청이 `Controller`에 도착하기 직전, Jackson이 JSON을 읽어 `CreateUserReq` 객체를 **자동 생성하고 필드명에 맞춰 값을 주입** *(※ `CreateUserReq`는 실행되는 함수가 아니라 요청 데이터를 담는 그릇!)*
3. **Controller (`create`)**: 값이 채워진 `CreateUserReq`를 받아 `userService.register(createUserReq)` 호출
4. **Service (`register`)**: `createUserReq.toUser()`로 DB용 Entity(`User`)로 변환 후 `userMapper.insert(user)` 호출
5. **Mapper & DB (`users.xml` → MySQL)**: `INSERT` 실행 후 `useGeneratedKeys="true" keyProperty="userId"`로 생성된 PK를 객체에 채우고, `Controller`가 `ResponseEntity.ok(ApiResponse.ok(...))`로 프론트에 응답

---

### 4. 📄 페이징 조회 (`GET` + `PageResponse<T>` + `LIMIT / OFFSET`)

데이터가 수천·수만 건일 때 한 번에 전부 보내면 느려지므로, **페이지 단위(`page`, `size`)**로 끊어서 조회합니다.

1. **Offset 계산 공식 (`Service`)**:
   ```java
   int offset = (page - 1) * size; // 1페이지면 0개 건너뛰고, 2페이지면 size개 건너뜀
   List<Post> foundPosts = postMapper.findPosts(offset, size);
   int totalElements = postMapper.countPosts();
   List<PostResp> content = foundPosts.stream().map(Post::toPostResp).toList();
   return new PageResponse<>(content, page, size, totalElements);
   ```
2. **MyBatis SQL (`posts.xml` / `users.xml`)**:
   ```xml
   <select id="findPosts" resultType="Post">
       select post_id, user_id, title, content
       from posts
       order by post_id
       limit #{size}
       offset #{offset}
   </select>
   ```
3. **총 페이지 수 계산 (`PageResponse<T>`)**:
   ```java
   this.totalPages = (int) Math.ceil((double) totalElements / size);
   // 예: 전체 25건, 페이지당 10건 -> 25.0 / 10 = 2.5 -> 올림(ceil) -> 총 3페이지
   ```

---

### 5. 📦 `ResponseEntity<?>` & 생성자 주입(`@RequiredArgsConstructor`)

#### ① `ResponseEntity<?>`를 쓰는 이유
* HTTP 응답의 3요소 **[① 상태 코드(200, 201, 400, 404, 500) + ② 헤더 + ③ 본문(`ApiResponse`)]**를 직접 제어해 프론트에 전달하는 포장 상자입니다.
* `?`(와일드카드)를 쓰면 성공 시 데이터, 실패 시 에러 객체 등 어떤 타입이든 유연하게 반환할 수 있습니다.
  * `ResponseEntity.ok(ApiResponse.ok(data))` → **200 OK** + 공통 포맷 응답

#### ② `@Autowired` 필드 주입 → `@RequiredArgsConstructor` 생성자 주입으로 업그레이드
* `study03`에서는 `@Autowired`를 필드에 직접 붙였지만, `study05`에서는 **`private final` + `@RequiredArgsConstructor`** 조합을 사용합니다.
* **장점**: 실행 중 의존성이 바뀌지 않도록 불변(`final`)을 보장하고, 테스트에서 `new`로 만들 때 필요한 객체를 빠뜨리면 컴파일 에러로 알 수 있는 **스프링 공식 권장 방식**입니다.

---

### 6. 🏷️ `study05` 사용 어노테이션 총정리

| 분류 | 어노테이션 | 역할 및 사용 이유 |
| :--- | :--- | :--- |
| **실행 & Bean** | `@SpringBootApplication` | 앱 시작점(`Study05Application`). 하위 패키지의 컴포넌트를 자동 스캔·등록 |
| **실행 & Bean** | `@RestController` | `@Controller + @ResponseBody`. 화면이 아닌 JSON 데이터로 응답하는 API 컨트롤러 |
| **실행 & Bean** | `@Service` | 비즈니스 로직을 담당하는 서비스 계층 Bean 등록 |
| **실행 & Bean** | `@Mapper` | MyBatis 매퍼 인터페이스 표시 (`resources/mapper/*.xml`과 자동 연결) |
| **웹 요청/매핑** | `@CrossOrigin` | 다른 포트(예: React `5173` → Spring `8080`)의 CORS 요청 허용 |
| **웹 요청/매핑** | `@RequestMapping` | 컨트롤러 전체의 공통 기본 URL 지정 (예: `/api/users`, `/api/posts`) |
| **웹 요청/매핑** | `@GetMapping` / `@PostMapping` | HTTP `GET`(조회) / `POST`(등록) 요청을 메서드에 연결 |
| **웹 요청/매핑** | `@RequestBody` | HTTP Body의 JSON 데이터를 자바 DTO 객체로 자동 변환해 주입 |
| **웹 요청/매핑** | `@RequestParam` | URL 쿼리스트링(`?page=1&size=10`) 값을 메서드 매개변수로 수신 |
| **웹 요청/매핑** | `@PathVariable` | URL 경로 자체의 값(`/api/users/{id}` → `10`)을 매개변수로 수신 |
| **MyBatis** | `@Param("이름")` | Mapper 매개변수가 2개 이상(`offset`, `size`)일 때 XML의 `#{이름}`과 매핑 |
| **Lombok** | `@Getter` | 모든 필드의 `getXxx()` 메서드 자동 생성 |
| **Lombok** | `@Data` | `@Getter` + `@Setter` + `@ToString` + `@EqualsAndHashCode` + `@RequiredArgsConstructor` 일괄 생성 |
| **Lombok** | `@NoArgsConstructor` | 기본 생성자 자동 생성 (Jackson/MyBatis가 객체 생성 시 필수) |
| **Lombok** | `@AllArgsConstructor` | 모든 필드를 받는 전체 생성자 자동 생성 |
| **Lombok** | `@RequiredArgsConstructor` | `private final` 필드만 받는 생성자 자동 생성 (생성자 주입 DI에 사용) |
| **유효성/예외** | `@Valid` | Controller에서 DTO 진입 직전에 유효성 검사 실행 (실패 시 `MethodArgumentNotValidException`) |
| **유효성/예외** | `@Pattern` | 정규표현식(`regexp`)과 실패 메시지(`message`)로 문자열 형식 검증 |
| **유효성/예외** | `@RestControllerAdvice` | 모든 컨트롤러에서 발생하는 예외를 한 곳에서 가로채 JSON으로 응답하는 전역 예외 처리기 |
| **유효성/예외** | `@ExceptionHandler` | 특정 예외 클래스(`MethodArgumentNotValidException`, `BusinessException` 등)를 잡아 처리할 메서드 지정 |

---

### 7. 🛠️ `study05` 실전 트러블슈팅 체크리스트

| 겪었던 오류 | 원인 | 해결 방법 |
| :--- | :--- | :--- |
| `application.yaml`에서 `mybatis:` 자동완성 불가 | `spring:` 안으로 들여쓰기됨 | `mybatis:`를 맨 왼쪽(0칸)으로 이동 |
| `@Mapper`에 빨간 줄 (`Cannot resolve symbol`) | `build.gradle` 수정 후 Gradle Sync 미실행 또는 `import` 누락 | 우측 Gradle 탭 **🔄 새로고침(`⌘+⇧+I`)** + `import org.apache.ibatis.annotations.Mapper;` |
| `resources/mapper` 안에 XML이 안 들어감 | `Directory` 대신 빈 `File`로 생성됨 | 빈 파일 삭제 후 `New → Directory`로 `mapper` 폴더 생성 |
| SQL 문법 오류 (`valuse`, `defalut`, `${...}`) | SQL 키워드 오타 및 `${}` 사용(따옴표 누락) | `values (default, #{username}, ...)`로 수정 (값 바인딩은 항상 `#{}`) |
| `POST /api/users` 두 번째 클릭 시 **500 에러** | `user_id`는 `AUTO_INCREMENT`지만 `username`이 `UNIQUE`라 `"test01"` 중복 불가 | `"test02"` 등 중복되지 않은 `username`으로 요청. 이후 `UserService`에 중복 확인을 추가함 (단, [10부 7번](#part10)의 오타를 먼저 고쳐야 동작) |
| 서버 실행 시 `Ambiguous mapping` 에러 | 같은 컨트롤러에 `@GetMapping` 메서드가 2개 존재 | 중복된 `@GetMapping` 중 안 쓰는 메서드 제거/주석 처리 |
| `Non-static method ... cannot be referenced` | 주입 변수(`userMapper`) 대신 인터페이스명(`UserMapper`)으로 호출 | 소문자 필드명 `userMapper.findUsers(...)`로 호출 |
| `@CrossOrigin`을 붙였는데도 CORS 에러 발생 | 컨트롤러 메서드에 `@PostMapping` 등 HTTP 매핑 어노테이션 누락 | 메서드에 `@PostMapping` 추가 후 서버 재시작 |
| DTO 값이 모두 `0` / `null`로 수신됨 | 컨트롤러 매개변수에 `@RequestBody` 누락 (`@ModelAttribute`로 동작) | 매개변수 앞에 `@RequestBody` 추가 |

---

### 8. 🛡️ 유효성 검사(Validation · `@Valid`) & 전역 예외 처리(`GlobalExceptionHandler`)

> **핵심 개념**: 프론트에서 잘못된 형식의 데이터(예: 한글 이름 칸에 `ㅁㅁㅁㅁ`이나 숫자·영어 입력)가 들어올 때, 서비스·DB까지 내려가기 전에 **입구(Controller)에서 자동 차단하고 통일된 에러 JSON으로 응답**하는 구조입니다.

#### 🔄 예외 가로채기 동작 흐름
```mermaid
flowchart LR
    REQ["📨 프론트/Swagger 요청<br/>(잘못된 데이터)"] --> VALID["🔍 @Valid 검사<br/>(CreatePostReq @Pattern 등)"]
    VALID -->|검증 통과| CTRL["🎮 Controller → Service → DB"]
    VALID -->|검증 실패!| EX["💥 MethodArgumentNotValidException<br/>(즉시 흐름 중단)"]
    EX -->|자동 가로채기| ADV["🛡️ @RestControllerAdvice<br/>(GlobalExceptionHandler)"]
    ADV --> RESP["📦 400 Bad Request<br/>ApiResponse.fail(FIELD_VALIDATION_ERROR, fieldErrorList)"]
```

#### ① 유효성 검사 적용 5단계
1. **라이브러리 추가** (`build.gradle`): `implementation 'org.springframework.boot:spring-boot-starter-validation'`
2. **DTO에 규칙 부착** (아래는 예시. 실제 코드는 `CreatePostReq`에 적용되어 있고 `CreateUserReq`의 `@Pattern`은 주석 상태):
   ```java
   @Pattern(regexp = "정규표현식", message = "조건에 맞지 않을 때 보낼 메시지")
   private String username;
   ```
3. **Controller에 `@Valid` 부착** (`UserController`):
   ```java
   @PostMapping
   public ResponseEntity<?> create(@Valid @RequestBody CreateUserReq createUserReq) { ... }
   ```
4. **자동 예외 발생**: 조건에 맞지 않는 값이 들어오면 스프링이 즉시 **`MethodArgumentNotValidException`**을 던져 이후 로직 실행을 자동 중단
5. **전역 예외 처리기가 가로채서 응답** (`GlobalExceptionHandler`):
   * `e.getBindingResult().getFieldErrors()`에서 실패한 필드명(`fieldName`)과 메시지(`message`)를 리스트로 모아 `ApiResponse.fail(ErrorCode.FIELD_VALIDATION_ERROR, fieldErrorList)`로 깔끔하게 반환!

#### ② 전역 예외 처리 3총사 (`global/exception`)
* **`ErrorCode` (`enum`)**: 프로젝트의 모든 에러 상태 코드와 메시지를 한 곳에서 관리
  * `USERNAME_DUPLICATE` (400), `USER_NOT_FOUND` (404), `POST_NOT_FOUND` (404), `FIELD_VALIDATION_ERROR` (400)
* **`BusinessException`**: 서비스 로직 중 에러가 필요할 때 `throw new BusinessException(ErrorCode.USER_NOT_FOUND);`처럼 직접 던지는 커스텀 예외
* **`GlobalExceptionHandler` (`@RestControllerAdvice`)**:
  * `@ExceptionHandler(MethodArgumentNotValidException.class)` → 400 + 필드별 에러 목록(`List<Map<String, String>>`) 반환
  * `@ExceptionHandler(BusinessException.class)` → `ErrorCode`에 정의된 상태 코드 + 메시지 반환
* **`ApiResponse.fail` 오버로딩**:
  * `ApiResponse.fail(ErrorCode)` → 일반 비즈니스 에러용 (`data = null`)
  * `ApiResponse.fail(ErrorCode, T data)` → 필드별 검증 에러 목록(`fieldErrorList`)을 함께 담을 때 사용

---

### 9. 📡 프론트엔드(React · Axios) → 백엔드(Spring Boot) 데이터 전송 완벽 정리 (`Student` 실습)

> 여기서는 실습한 코드를 정리합니다. 입력 폼, 파일 업로드, 에러 표시까지 포함한 전체 통신 방법은 [12부](#part12)에 있습니다.

> **핵심 개념**: 브라우저(React `localhost:5173`)가 가지고 있는 JavaScript 객체를 **JSON 문자열**로 변환해 HTTP `POST` 요청의 **Body(본문)**에 담아 보내면, Spring Boot(`localhost:8080`)가 **CORS 검사 통과 → URL/HTTP 메서드 매핑 → JSON 역직렬화(`@RequestBody`) → DTO 수신 및 Entity 변환** 순서로 데이터를 받아 처리합니다.

#### 🔄 전체 데이터 전송 흐름

```mermaid
sequenceDiagram
    autonumber
    actor User as 사용자 (브라우저)
    participant React as 프론트엔드 (React · :5173)
    participant Spring as 백엔드 Controller (Spring · :8080)
    participant DTO as CreateStudentRequest (DTO)

    User->>React: 1. [전송하기] 버튼 클릭
    React->>Spring: 2. OPTIONS /api/students (CORS 사전 검사)
    Spring-->>React: 3. @CrossOrigin + @PostMapping 확인 후 허용 응답
    React->>Spring: 4. POST /api/students + JSON Body 전송
    Spring->>DTO: 5. @RequestBody (Jackson이 JSON → 자바 객체로 변환)
    Spring-->>React: 6. ResponseEntity.ok(...) 응답 반환
    React->>User: 7. .then(s => console.log(s)) 콘솔 출력
```

---

#### ① 프론트엔드: Axios로 데이터 전송 (`main.jsx`)

`axios.post(요청 URL, 보낼 데이터 객체)` 형태로 호출하면, Axios가 두 번째 인자인 JS 객체를 자동으로 JSON 문자열(`Content-Type: application/json`)로 변환해 HTTP 요청 본문(Body)에 실어 보냅니다.

```jsx
import { createRoot } from 'react-dom/client'
import axios from "axios";

createRoot(document.getElementById('root')).render(<App />)

function App() {

  // axios.post(URL, 전송할 객체)
  const handleSubmitOnClick = () => {
    axios.post("http://localhost:8080/api/students", {
      studentId: 1,
      name: "테스트",
      age: 20,
      address: "부산시 해운대구"
    }).then(s => console.log(s)); // 백엔드 응답 확인
  }

  return (
    <>
      <button onClick={handleSubmitOnClick}>전송하기</button>
    </>
  );
}
```

> **주의**: 여기서 보낸 키 이름(`studentId`, `name`, `age`, `address`)은 백엔드 DTO 클래스의 **필드명과 대소문자까지 정확히 일치**해야 자동 매핑됩니다. `studentId` 같은 `int` 필드는 키를 아예 빼면 400이 납니다.

---

#### ② 백엔드 수신용 DTO & Entity (`CreateStudentRequest.java`, `Student.java`)

프론트에서 날아온 JSON 데이터를 안전하게 받아주는 상자가 **DTO(`CreateStudentRequest`)**이며, 이후 DB 저장용 객체인 **Entity(`Student`)**로 변환해 `Mapper`에 전달합니다.

```java
// domain/student/dto/CreateStudentRequest.java
package com.korai.study05.domain.student.dto;

import com.korai.study05.domain.student.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data                 // Getter, Setter, toString 자동 생성 (JSON 역직렬화 및 콘솔 출력에 필요)
@AllArgsConstructor   // 전체 필드 생성자
@NoArgsConstructor    // 기본 생성자 (★Jackson이 빈 객체를 먼저 생성할 때 필수)
public class CreateStudentRequest {
    private int studentId;
    private String name;
    private int age;
    private String address;

    // 프론트로부터 받은 DTO 객체를 DB 저장용 Entity(Student)로 변환
    public Student toStudent() {
        return new Student(0, name, age, address);
    }
}
```

```java
// domain/student/entity/Student.java
package com.korai.study05.domain.student.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {
    private int studentId;
    private String name;
    private int age;
    private String address;
}
```

```java
// domain/student/mapper/StudentMapper.java
package com.korai.study05.domain.student.mapper;

import com.korai.study05.domain.student.entity.Student;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface StudentMapper {
    int insert(Student student);
}
```

---

#### ③ 백엔드 수신 창구: Controller (`StudentController.java`)

```java
// domain/student/controller/StudentController.java
package com.korai.study05.domain.student.controller;

import com.korai.study05.domain.student.dto.CreateStudentRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin                        // 1. 다른 포트(5173 → 8080) 요청 허용 (CORS 해결)
@RestController                     // 2. JSON 응답 전용 컨트롤러 등록
@RequestMapping("/api/students")    // 3. 공통 요청 주소 지정
public class StudentController {

    @PostMapping                    // 4. HTTP POST /api/students 요청을 이 메서드에 연결
    public ResponseEntity<?> create(@RequestBody CreateStudentRequest createStudentRequest) {
        // 5. @RequestBody: HTTP Body의 JSON을 CreateStudentRequest 객체로 자동 변환
        System.out.println(createStudentRequest);
        return ResponseEntity.ok(null);
    }
}
```

| 어노테이션 | 역할 | 빠뜨렸을 때 발생하는 문제 |
| :--- | :--- | :--- |
| `@CrossOrigin` | 프론트(`5173`)와 백엔드(`8080`)의 포트 차이로 인한 CORS 차단 해제 | 브라우저에서 `blocked by CORS policy` 에러 발생 |
| `@PostMapping` | `POST /api/students` 요청 및 CORS 사전 요청(`OPTIONS`)을 메서드에 연결 | 매핑할 핸들러가 없어 `@CrossOrigin`이 동작하지 않고 CORS 에러 발생 |
| `@RequestBody` | HTTP 요청 본문(JSON Body)을 자바 DTO 객체로 역직렬화 | 쿼리 파라미터(`@ModelAttribute`)로 해석해 모든 필드가 `0`, `null`로 들어옴 |

---

#### ④ 실습에서 실제로 겪은 2가지 오류와 해결 과정

| 증상 (에러 로그 / 출력 결과) | 원인 | 잘못된 코드 vs 올바른 코드 |
| :--- | :--- | :--- |
| `blocked by CORS policy: No 'Access-Control-Allow-Origin' header` | `@CrossOrigin`은 붙였지만 메서드에 `@PostMapping`이 빠져 요청 매핑 자체가 실패 | ❌ `public ResponseEntity<?> create(...)` <br/> ✅ `@PostMapping` 추가 |
| `CreateStudentRequest(studentId=0, name=null, age=0, address=null)` | 매개변수에 `@RequestBody`가 빠져 Axios가 보낸 JSON Body를 읽지 못하고 빈 객체 생성 | ❌ `create(CreateStudentRequest req)` <br/> ✅ `create(@RequestBody CreateStudentRequest req)` |

---

<a id="part9"></a>
## 🤖 9부. `study04` · `study06` — IoC/DI 실습과 Spring Security

### 1. `study04`: 스프링이 객체를 조립하는 것 확인하기

```text
UserController     ─@Autowired→            UserService     ─@Autowired→            UserRepository
UserRoleController ─@Autowired→            UserRoleService ─@AllArgsConstructor→   UserRoleRepository
```

| 코드 | 배우는 점 |
| :--- | :--- |
| `@Autowired private UserService userService;` | 필드 주입 |
| `@AllArgsConstructor` + `private UserRoleRepository ...` | 생성자 주입. **생성자가 하나뿐이면 `@Autowired`를 생략**할 수 있음 |
| `Study01 implements CommandLineRunner` | Bean으로 등록하면 서버가 켜진 직후 스프링이 `run()`을 한 번 호출 → 콘솔에 `실행!` |

컨트롤러에 URL 매핑은 없습니다. API가 아니라 **조립 과정**을 보는 프로젝트입니다.

### 2. `study06`: 로봇과 무기로 이해하는 DI

`iocAndDi` 패키지의 예제입니다. 로봇이 공격하려면 무기가 필요합니다. 즉 **로봇이 무기에 의존**합니다.

```java
로봇 r = new 로봇(new 칼());   // 생성자 주입
r.setW(new 칼());              // setter 주입
```

`로봇`은 `칼`이 아니라 인터페이스 `무기`를 필드 타입으로 가집니다. 그래서 `총 implements 무기`를 새로 만들어도 `로봇` 코드는 그대로입니다. 여기서 `new`와 조립을 사람 대신 하는 것이 **IoC 컨테이너**입니다.

| 예제 | 스프링 |
| :--- | :--- |
| `무기` 인터페이스 | `PasswordEncoder` |
| `칼` 구현체 | `BCryptPasswordEncoder` |
| `Main`에서 `new`로 조립 | `SecurityConfig`의 `@Bean` 메서드 + 자동 주입 |

### 3. `@Component`와 `@Bean`

| | `@Component` 계열 | `@Bean` |
| :--- | :--- | :--- |
| 붙이는 곳 | 클래스 | `@Configuration` 클래스의 메서드 |
| 객체를 만드는 주체 | 스프링이 생성자 호출 | 내가 `new`로 만들어 반환 |
| 언제 쓰나 | **내가 만든** 클래스 | **라이브러리** 클래스, 생성 과정에 설정이 필요할 때 |

### 4. Spring Security 설정 읽기 (`SecurityConfig`)

Security를 추가하면 요청이 컨트롤러에 도착하기 **전에** 필터들을 통과해야 합니다.

```mermaid
flowchart LR
    R["요청"] --> CORS["CORS 검사"] --> AUTH{"/api/auth/** ?"}
    AUTH -->|예| C["컨트롤러"]
    AUTH -->|"아니오 + 인증 없음"| X["403"]
```

| 설정 | 의미 |
| :--- | :--- |
| `.cors(...)` | 허용할 출처·메서드·헤더를 한 곳에서 관리 (`@CrossOrigin` 대체) |
| `.csrf(disable)` | CSRF 방어 끄기. 쿠키로 인증하지 않고 헤더에 토큰을 담는 방식을 전제로 함 |
| `.formLogin(disable)`, `.httpBasic(disable)` | 기본 로그인 화면과 브라우저 로그인 창 끄기 |
| `SessionCreationPolicy.STATELESS` | 서버가 로그인 상태를 세션에 저장하지 않음 |
| `.requestMatchers("/api/auth/**").permitAll()` | 회원가입·로그인은 누구나 가능 |
| `.anyRequest().authenticated()` | 나머지는 인증 필요 |

**지금 설정에서 겪는 일**

* **Swagger도 403입니다.** 열어 보려면 허용 목록에 추가합니다.
  ```java
  .requestMatchers("/api/auth/**", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
  ```
* **JSON 형식이 틀리거나 `/api/auth` 아래 없는 주소를 불러도 403이 나옵니다.** 스프링이 오류를 `/error`로 넘기는데 그 주소도 인증이 필요해서, 원래의 400이나 404가 403에 가려집니다. 개발 중에는 `"/error"`도 허용하면 원인을 볼 수 있습니다.
* 인증 방법(JWT 필터 등)이 아직 없어서 `/api/auth/**` 외의 API는 호출할 수 없습니다.

### 5. 비밀번호는 해시로 저장

```java
String hash = passwordEncoder.encode("abcd1234!");              // 가입: 해시 저장
boolean ok = passwordEncoder.matches("abcd1234!", hash);        // 로그인: 비교
```

* BCrypt는 되돌릴 수 없고, 같은 비밀번호라도 매번 다른 결과가 나옵니다. 그래서 `equals`가 아니라 **`matches`로 비교**합니다.
* `study06`이 `User`와 `UserCredentials(passwordHash)`를 나눈 것도 비밀번호를 따로 다루기 위해서입니다.
* `AuthenticationController`의 `System.out.println(signupRequest)`는 **비밀번호 원문까지 콘솔에 출력**합니다. `password` 필드에 `@ToString.Exclude`를 붙이면 막을 수 있습니다.
* 현재 `signup`은 검증까지만 하고 DB에 저장하지는 않습니다. `study06`의 `build.gradle`에는 아직 MyBatis가 없습니다.

---

<a id="part10"></a>
## 📚 10부. 함께 알아 두면 좋은 개념

### 1. 요청 하나가 지나가는 길

```mermaid
flowchart LR
    A["요청"] --> F["필터<br/>(Security)"] --> D["DispatcherServlet"] --> I["인터셉터"] --> V["JSON → DTO 변환<br/>+ @Valid"] --> C["Controller"] --> S["Service"] --> M["Mapper"]
    V -.->|실패| E["@RestControllerAdvice"]
    C -.->|예외| E
    S -.->|예외| E
```

필터에서 막힌 요청(403)은 컨트롤러 단계까지 가지 않으므로 `GlobalExceptionHandler`가 잡지 못합니다.

### 2. 상태 코드 선택하기

| 상황 | 코드 |
| :--- | :--- |
| 조회·수정 성공 | 200 OK |
| 등록 성공 | 201 Created |
| 성공했지만 줄 내용이 없음 | 204 No Content |
| 입력값이 잘못됨 | 400 Bad Request |
| 로그인하지 않음 / 권한 없음 | 401 Unauthorized / 403 Forbidden |
| 대상이 없음 | 404 Not Found |
| 이미 있는 값과 충돌 (아이디 중복) | 409 Conflict (실습 코드의 `USERNAME_DUPLICATE`는 400 사용) |
| 서버 내부 오류 | 500 Internal Server Error |

### 3. 검증 어노테이션

| 어노테이션 | `null` | `""` | `"   "` | 용도 |
| :--- | :---: | :---: | :---: | :--- |
| `@NotNull` | ❌ | ✅ | ✅ | 값이 있는지 |
| `@NotEmpty` | ❌ | ❌ | ✅ | 글자·목록이 비었는지 |
| `@NotBlank` | ❌ | ❌ | ❌ | 필수 글자 입력칸 |
| `@Size(min, max)` | ✅ | 길이 검사 | 길이 검사 | 글자 수 |
| `@Pattern` | ✅ | 정규식 검사 | 정규식 검사 | 형식 |
| `@Email` | ✅ | ✅ | ❌ | 이메일 |
| `@Min` / `@Max` | ✅ | - | - | 숫자 범위 |

* 대부분의 검사는 **`null`을 통과**시킵니다. 그래서 `SignupRequest`가 `@NotNull`과 `@Pattern`을 함께 씁니다.
* 프론트의 검증은 **편의**, 백엔드의 검증은 **안전**을 위한 것입니다. 프론트 검증은 Swagger나 Postman으로 우회할 수 있으므로 백엔드 검증은 항상 필요합니다.

### 4. `#{}`와 `${}`

`#{}`는 값을 `?`로 따로 전달해 안전하고, `${}`는 SQL에 글자를 그대로 끼워 넣어 SQL 인젝션에 취약합니다. **값은 항상 `#{}`** 를 씁니다.

### 5. `@Transactional`

여러 SQL을 **전부 성공 또는 전부 취소**로 묶습니다. INSERT·UPDATE·DELETE가 두 번 이상인 Service 메서드에 붙입니다. 기본 설정에서는 `RuntimeException`과 `Error`일 때 취소되므로, `RuntimeException`을 상속한 `BusinessException`도 취소 대상입니다.

### 6. 중복 확인만으로는 부족한 이유

`UserService.register()`는 조회로 중복을 확인한 뒤 저장합니다. 두 사람이 **동시에** 같은 아이디로 가입하면 둘 다 "없음"을 확인하고 저장을 시도할 수 있습니다. 그래서 DB의 `UNIQUE` 제약이 최후의 방어선으로 꼭 필요합니다.

### 7. 지금 코드에서 직접 고쳐 볼 것

| 위치 | 현재 | 결과 | 고치는 법 |
| :--- | :--- | :--- | :--- |
| `study05` `users.xml`의 `findUserByUsername` | `username = #[username]` | `POST /api/users`가 항상 **500**. MySQL이 `#` 뒤를 주석으로 읽어 문장이 끊김 | `#{username}` |
| `study05` `CreatePostReq` | `@Min(1)`이 `postId`에 붙음 | 새 글인데도 `postId`를 1 이상으로 보내야 함 | `postId`를 지우고 `@Min(1)`은 `userId`에 |
| `study05` `CreateUserReq` | 검증이 주석 처리됨 | `@Valid`가 있어도 검사하는 내용이 없음 | `@NotBlank`, `@Pattern` 추가 |
| `study05` `StudentController` | `ResponseEntity.ok(null)` | 프론트가 받는 데이터가 없음 | `ApiResponse.ok(...)` 반환 |
| `study06` `resources/` 폴더 | `src/main/resources` 밖에 있음 | 이 안의 `mapper`는 사용되지 않음 | `src/main/resources/mapper`로 옮기고 패키지를 `study06`으로 변경 |

---

<a id="part11"></a>
## 🚀 11부. GitHub에 올리기 (Git Push)

```bash
git status
```

```bash
git add .
```

```bash
git commit -m "docs: update study notes"
```

```bash
git push origin main
```

`git status`로 `.env` 같은 비밀 파일이 목록에 없는지 **먼저 확인**합니다. `.gitignore`는 이미 커밋된 파일에는 효과가 없습니다. 비밀번호를 한 번이라도 올렸다면 파일을 지워도 기록에 남으므로 **비밀번호 자체를 바꿔야** 합니다.

---

<a id="part12"></a>
## 📡 12부. 프론트엔드 ↔ 백엔드 통신 방법

**프론트가 가진 정보를 백엔드로 어떻게 넘기고, 결과를 어떻게 받는가**를 정리한 장입니다. 프론트는 React(`localhost:5173`), 백엔드는 스프링(`localhost:8080`) 기준입니다.

1. [먼저 큰 그림](#c1)
2. [가장 간단한 예제: 입력값 보내기](#c2)
3. [데이터를 담는 5가지 방법](#c3)
4. [fetch와 axios 비교](#c4)
5. [응답 받아서 화면에 그리기](#c5)
6. [에러 받아서 보여 주기](#c6)
7. [CORS 해결 방법 3가지](#c7)
8. [타입 맞추기](#c8)
9. [주소와 토큰을 한 곳에서 관리하기](#c9)
10. [안 될 때 확인하는 순서](#c10)

<a id="c1"></a>
### 1. 먼저 큰 그림

```mermaid
sequenceDiagram
    actor U as 사용자
    participant R as React (state)
    participant C as Controller
    participant S as Service / DB

    U->>R: 입력
    Note over R: { name: "홍길동", age: 20 }
    R->>C: 요청: 메서드 + 주소 + 데이터(JSON)
    Note over C: JSON → DTO (@RequestBody)
    C->>S: DTO 전달
    S-->>C: 결과
    C-->>R: 응답: 상태 코드 + ApiResponse(JSON)
    Note over R: setState → 화면 갱신
    R-->>U: 결과 표시
```

프론트와 백엔드가 맞춰야 할 약속은 네 가지입니다.

| 약속 | 프론트 | 백엔드 |
| :--- | :--- | :--- |
| ① 주소 | `"/api/students"` | `@RequestMapping("/api/students")` |
| ② 메서드 | `axios.post` | `@PostMapping` |
| ③ 데이터 위치 | 본문, 쿼리스트링, 주소 | `@RequestBody`, `@RequestParam`, `@PathVariable` |
| ④ 이름과 타입 | `{ name: "홍길동" }` | `private String name;` |

<a id="c2"></a>
### 2. 가장 간단한 예제: 입력값 보내기

`study05`의 `StudentController`로 바로 해 볼 수 있습니다.

```bash
npm install axios
```

**프론트: `StudentForm.jsx`**

```jsx
import { useState } from "react";
import axios from "axios";

export default function StudentForm() {
  // 1. 프론트가 가지고 있는 정보 (state)
  const [form, setForm] = useState({ name: "", age: "", address: "" });
  const [result, setResult] = useState("");

  // 2. input에 입력할 때마다 state 갱신 (name 속성 = 바꿀 필드 이름)
  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  // 3. 전송 버튼을 누르면 state를 백엔드로 넘김
  const handleSubmit = async (e) => {
    e.preventDefault(); // form 기본 동작(페이지 새로고침) 막기
    try {
      const response = await axios.post("http://localhost:8080/api/students", {
        studentId: 0, // 새로 등록하는 데이터라 아직 번호가 없음
        name: form.name,
        age: Number(form.age), // input 값은 항상 문자열이라 숫자로 변환
        address: form.address,
      });
      setResult(`전송 성공 (상태 코드 ${response.status})`);
    } catch (error) {
      setResult(`전송 실패: ${error.message}`);
    }
  };

  return (
    <form onSubmit={handleSubmit}>
      <input name="name" value={form.name} onChange={handleChange} placeholder="이름" />
      <input name="age" type="number" value={form.age} onChange={handleChange} placeholder="나이" />
      <input name="address" value={form.address} onChange={handleChange} placeholder="주소" />
      <button type="submit">전송하기</button>
      <p>{result}</p>
    </form>
  );
}
```

**백엔드: `StudentController.java`** (이미 있는 코드)

```java
@CrossOrigin
@RestController
@RequestMapping("/api/students")
public class StudentController {

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateStudentRequest createStudentRequest) {
        System.out.println(createStudentRequest);
        return ResponseEntity.ok(null);
    }
}
```

**IntelliJ 콘솔 결과**

```text
CreateStudentRequest(studentId=0, name=홍길동, age=20, address=부산)
```

> **`studentId`를 빼면 400이 납니다.** `study05`의 DTO에서는 `int` 필드에 해당하는 키가 없으면 `Cannot map null into type int` 오류가 납니다. 새로 등록할 때 번호는 필요 없으니, DTO에서 `studentId`를 **지우는 것이 가장 좋은 해결책**입니다. 값이 없을 수도 있는 숫자라면 `int` 대신 `Integer`를 씁니다.

**보낸 값을 다시 받아 보기**: 컨트롤러의 마지막 줄을 바꾸면 프론트에서 결과를 확인할 수 있습니다.

```java
return ResponseEntity.ok(ApiResponse.ok(createStudentRequest));
```

```js
console.log(response.data.data.name); // 홍길동
```

<a id="c3"></a>
### 3. 데이터를 담는 5가지 방법

| 방법 | 언제 쓰나 | 스프링에서 받기 |
| :--- | :--- | :--- |
| ① 주소 | 어떤 대상인지 (번호) | `@PathVariable` |
| ② 쿼리스트링 | 검색, 정렬, 페이징 | `@RequestParam` |
| ③ JSON 본문 | 등록, 수정 | `@RequestBody` |
| ④ FormData | 파일 업로드 | `@RequestParam MultipartFile` |
| ⑤ 헤더 | 로그인 토큰 | `@RequestHeader`, 보통은 Security 필터 |

아래의 `/api/demo` 주소는 설명을 위한 것이라 저장소에는 없습니다.

#### ① 주소에 담기

```js
axios.get(`http://localhost:8080/api/demo/students/${studentId}`);
```

```java
@GetMapping("/students/{studentId}")
public ResponseEntity<?> getStudent(@PathVariable int studentId) { ... }
```

#### ② 쿼리스트링에 담기

```js
// → /api/demo/students?keyword=홍길동&page=2 (한글은 자동 인코딩)
axios.get("http://localhost:8080/api/demo/students", {
  params: { keyword: "홍길동", page: 2 },
});
```

```java
@GetMapping("/students")
public ResponseEntity<?> search(@RequestParam(defaultValue = "") String keyword,
                                @RequestParam(defaultValue = "1") int page) { ... }
```

`defaultValue`가 없는데 값을 보내지 않으면 400입니다. `study05`의 `GET /api/posts`도 `page`와 `size`를 꼭 보내야 합니다.

#### ③ JSON 본문에 담기

```js
const student = { studentId: 10, name: "김철수", age: 21, address: "서울" };

axios.post("http://localhost:8080/api/demo/students", student);     // 등록
axios.put("http://localhost:8080/api/demo/students/10", student);   // 수정: 주소 + 본문
axios.delete("http://localhost:8080/api/demo/students/10");         // 삭제: 주소만
```

```java
@PutMapping("/students/{studentId}")
public ResponseEntity<?> update(@PathVariable int studentId,
                                @RequestBody CreateStudentRequest request) { ... }
```

#### ④ 파일 보내기

파일은 JSON에 담기 어려워 `FormData`를 씁니다.

```js
const handleFileChange = async (e) => {
  const formData = new FormData();
  formData.append("title", "프로필");
  formData.append("file", e.target.files[0]); // <input type="file" onChange={handleFileChange} />

  await axios.post("http://localhost:8080/api/demo/files", formData);
};
```

```java
@PostMapping("/files")
public ResponseEntity<?> upload(@RequestParam String title,
                                @RequestParam MultipartFile file) { ... }
```

`Content-Type`은 직접 적지 않습니다. 브라우저가 파일 경계값(`boundary`)까지 넣어 자동으로 만듭니다. 스프링 부트의 기본 용량 제한은 파일당 1MB이며 `spring.servlet.multipart.max-file-size`로 바꿉니다.

#### ⑤ 헤더에 담기

```js
axios.get("http://localhost:8080/api/demo/me", {
  headers: { Authorization: `Bearer ${token}` },
});
```

> **주소에 비밀번호나 토큰을 담지 마세요.** 주소는 브라우저 기록과 서버 로그에 남습니다. 본문에 담더라도 실제 서비스에서는 **HTTPS**가 있어야 전송 중에 보호됩니다.

<a id="c4"></a>
### 4. fetch와 axios 비교

같은 요청을 `fetch`로 쓰면 이렇게 됩니다.

```js
const response = await fetch("http://localhost:8080/api/students", {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({ studentId: 0, name: "홍길동", age: 20, address: "부산" }),
});

if (!response.ok) throw new Error(`요청 실패: ${response.status}`);
```

| | `fetch` | `axios` |
| :--- | :--- | :--- |
| 설치 | 브라우저 내장 | `npm install axios` |
| 객체 → JSON | `JSON.stringify()` 직접 | 자동 |
| `Content-Type` | 직접 작성 | 자동 |
| 응답 본문 | `await response.json()` | `response.data` |
| 400, 500 응답 | **예외가 아님**, `response.ok` 확인 | 예외 → `catch`로 이동 |
| 공통 설정 | 직접 함수로 만들기 | `axios.create()` |

<a id="c5"></a>
### 5. 응답 받아서 화면에 그리기

`data`가 두 번 나오는 이유부터 확인합니다.

```text
response              axios의 응답 (status, headers, data ...)
└─ .data              서버가 보낸 JSON = ApiResponse (success, code, message, data)
   └─ .data           실제 데이터 = PageResponse (content, page, totalPages ...)
```

`study05`의 게시글 페이징을 화면에 연결한 예제입니다.

```jsx
import { useEffect, useState } from "react";
import axios from "axios";

export default function PostList() {
  const [page, setPage] = useState(1);
  const [pageData, setPageData] = useState(null);

  // page가 바뀔 때마다 다시 조회
  useEffect(() => {
    axios
      .get("http://localhost:8080/api/posts", { params: { page, size: 10 } })
      .then((response) => setPageData(response.data.data)) // axios의 data → ApiResponse의 data
      .catch((error) => console.error(error));
  }, [page]);

  if (!pageData) return <p>불러오는 중...</p>;

  return (
    <>
      <ul>
        {pageData.content.map((post) => (
          <li key={post.postId}>{post.title}</li>
        ))}
      </ul>
      <button disabled={page <= 1} onClick={() => setPage(page - 1)}>이전</button>
      <span>{pageData.page} / {pageData.totalPages}</span>
      <button disabled={page >= pageData.totalPages} onClick={() => setPage(page + 1)}>다음</button>
    </>
  );
}
```

버튼 클릭 → `setPage` → `page` 변경 → `useEffect` 재실행 → 새 요청 → `setPageData` → 화면 갱신 순서로 이어집니다.

<a id="c6"></a>
### 6. 에러 받아서 보여 주기

`study06`의 회원가입에 잘못된 값을 보내면 `GlobalExceptionHandler`가 이렇게 응답합니다.

```json
{
  "success": false,
  "code": "FIELD_VALIDATION_ERROR",
  "message": "데이터 형식이 일치하지 않습니다..",
  "data": [
    { "fieldName": "email", "message": "올바른 이메일 형식이 아닙니다." },
    { "fieldName": "nickname", "message": "닉네임을 입력해 주세요." }
  ]
}
```

이 목록을 입력칸 아래의 메시지로 바꿔 줍니다.

```jsx
import { useState } from "react";
import axios from "axios";

export default function SignupForm() {
  const [form, setForm] = useState({ email: "", password: "", nickname: "" });
  const [errors, setErrors] = useState({}); // { email: "메시지", ... }
  const [message, setMessage] = useState("");

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm((prev) => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setErrors({});
    setMessage("");
    try {
      const { data: body } = await axios.post("http://localhost:8080/api/auth/signup", form);
      setMessage(body.message); // "요청성공"
    } catch (error) {
      if (!error.response) {
        setMessage("서버에 연결할 수 없습니다."); // 서버 꺼짐, CORS 차단 등
        return;
      }
      const body = error.response.data; // ApiResponse.fail(...)
      if (body.code === "FIELD_VALIDATION_ERROR") {
        // [{ fieldName, message }, ...] → { 필드명: 메시지 }
        setErrors(Object.fromEntries(body.data.map((it) => [it.fieldName, it.message])));
      } else {
        setMessage(body.message ?? "요청에 실패했습니다.");
      }
    }
  };

  return (
    <form onSubmit={handleSubmit}>
      <input name="email" value={form.email} onChange={handleChange} placeholder="이메일" />
      <p>{errors.email}</p>
      <input name="password" type="password" value={form.password} onChange={handleChange} placeholder="비밀번호" />
      <p>{errors.password}</p>
      <input name="nickname" value={form.nickname} onChange={handleChange} placeholder="닉네임" />
      <p>{errors.nickname}</p>
      <button type="submit">회원가입</button>
      <p>{message}</p>
    </form>
  );
}
```

| `catch`에서 확인할 값 | 의미 |
| :--- | :--- |
| `error.response`가 있음 | 서버가 4xx·5xx로 **응답함** → `error.response.status`, `error.response.data` |
| `error.response`가 없음 | 응답을 **받지 못함** → 서버 꺼짐, 주소 오류, CORS 차단 |

JSON 변환 실패(예: 숫자 칸에 글자)는 `@Valid`보다 먼저 일어나므로 위 형식으로 오지 않습니다. 스프링의 기본 오류 응답이 옵니다.

<a id="c7"></a>
### 7. CORS 해결 방법 3가지

브라우저는 출처(프로토콜 + 호스트 + 포트)가 다르면, 서버가 허용하지 않은 응답을 스크립트에 넘겨주지 않습니다.

JSON을 보내는 `POST`나 `PUT`, `DELETE`는 본 요청 전에 **`OPTIONS` 요청으로 먼저 허락**을 구합니다. 이를 프리플라이트(preflight)라고 합니다.

| 방법 | 어디에 | 어울리는 상황 |
| :--- | :--- | :--- |
| ① `@CrossOrigin` | 컨트롤러 | 작은 실습 (`study05`) |
| ② `CorsConfigurationSource` | `SecurityConfig` | Security 사용, 전체 공통 적용 (`study06`) |
| ③ 개발 서버 프록시 | 프론트 `vite.config.js` | 개발 중 백엔드를 고치지 않고 해결 |

**③ 프록시 예제**

```js
import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      "/api": "http://localhost:8080",
    },
  },
});
```

```js
axios.get("/api/posts", { params: { page: 1, size: 10 } }); // 호스트를 뺀 주소로 호출
```

브라우저는 같은 출처인 5173으로 요청하고, Vite가 8080으로 대신 전달합니다. 개발 서버에서만 동작하므로 배포할 때는 별도 설정이 필요합니다.

**주의할 점**

* `@CrossOrigin`만 쓰면 모든 출처가 허용됩니다. 실제 서비스에서는 `@CrossOrigin(origins = "https://내-도메인")`처럼 제한합니다.
* `allowCredentials(true)`와 `allowedOrigins("*")`는 함께 쓸 수 없습니다. `study06`이 주소를 하나씩 적은 이유입니다.
* CORS는 **보안 인증이 아닙니다.** 브라우저 밖(Postman 등)의 요청은 막지 못합니다.

<a id="c8"></a>
### 8. 타입 맞추기

| JavaScript | Java | 주의 |
| :--- | :--- | :--- |
| `"홍길동"` | `String` | |
| `20` | `int`, `Integer` | `input` 값은 글자. `"20"`은 변환되지만 `""`는 400이 되므로 `Number()`로 바꾸고 빈칸도 확인 |
| `true` | `boolean` | 체크박스는 `e.target.checked` |
| `"2000-01-15"` | `LocalDate` | |
| `"2026-12-23T14:30:00"` | `LocalDateTime` | `toISOString()`은 UTC라서 한국 시간과 9시간 차이 |
| `["a", "b"]` | `List<String>` | |
| `{ ... }` | DTO 클래스 | |

| 이름·값의 문제 | 결과 |
| :--- | :--- |
| 이름이 다름 (`userName` ↔ `username`) | 오류 없이 `null` |
| DTO에 없는 키를 더 보냄 | 무시 |
| `int` 칸에 `"스물"` | 400 |
| 자바 필드가 `boolean isOpen` | JSON 이름은 `open`. `isOpen`으로 보내면 무시됨 ([Q8](#q8)) |

<a id="c9"></a>
### 9. 주소와 토큰을 한 곳에서 관리하기

매번 `http://localhost:8080`을 적으면 배포할 때 전부 고쳐야 합니다. 파일 하나로 모읍니다.

```properties
# 프론트 프로젝트의 .env.development
VITE_API_URL=http://localhost:8080
```

```js
// src/api.js
import axios from "axios";

export const api = axios.create({
  baseURL: import.meta.env.VITE_API_URL,
});

// 모든 요청 직전에 실행 → 토큰이 있으면 헤더에 추가
api.interceptors.request.use((config) => {
  const token = localStorage.getItem("accessToken");
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});
```

```js
import { api } from "./api";

api.get("/api/posts", { params: { page: 1, size: 10 } });
```

* `VITE_`로 시작하는 값은 **빌드 결과에 그대로 들어가 누구나 볼 수 있습니다.** 비밀번호나 비밀 키는 넣지 않습니다.
* `localStorage`는 간단하지만 악성 스크립트(XSS)가 읽을 수 있습니다. 실제 서비스에서는 `HttpOnly` 쿠키 방식도 함께 검토합니다. 쿠키로 인증한다면 CSRF 방어가 다시 필요합니다.

**다음에 배울 토큰 로그인의 흐름** (아직 저장소에 구현되지 않음)

```mermaid
sequenceDiagram
    participant R as React
    participant S as Spring
    R->>S: POST /api/auth/login (이메일, 비밀번호)
    Note over S: passwordEncoder.matches()로 확인
    S-->>R: accessToken
    Note over R: 토큰 보관
    R->>S: GET /api/... + Authorization: Bearer 토큰
    Note over S: 필터가 토큰 검증
    S-->>R: 데이터
```

<a id="c10"></a>
### 10. 안 될 때 확인하는 순서

1. **개발자 도구(F12) → Network 탭**에서 요청이 나갔는지 봅니다. 없으면 버튼 이벤트 등 프론트 문제입니다.
2. **상태 코드**를 봅니다.

| 증상 | 의심할 곳 |
| :--- | :--- |
| `CORS policy` | `@CrossOrigin`이나 CORS 설정, 매핑 어노테이션 누락 |
| `Network Error`, `ERR_CONNECTION_REFUSED` | 서버가 꺼져 있음, 포트 오류 |
| 400 | 타입 불일치, 필수값 누락, 검증 실패 |
| 403 | Security 허용 목록, 허용되지 않은 출처, 또는 가려진 다른 오류 ([9부](#part9)) |
| 404 | 주소 오타, 매핑 누락 |
| 405 | `axios.get` ↔ `@PostMapping`처럼 메서드가 다름 |
| 415 | `Content-Type: application/json` 누락 |
| 500 | IntelliJ 콘솔의 `Caused by` 확인 |

3. **Payload 탭**에서 실제로 보낸 값의 이름과 타입을 확인합니다.
4. **같은 값을 Swagger로** 보내 봅니다. Swagger에서도 실패하면 백엔드, Swagger에서만 성공하면 프론트나 CORS 문제입니다.
5. 컨트롤러의 `System.out.println(dto)`로 **어디까지 도착했는지** 확인합니다.
