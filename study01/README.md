# 🍃 study01 — 첫 스프링 부트: 요청 받고 응답하기

> **배우는 것**: 프로젝트 생성 · `@Controller`와 `@RestController`의 차이 · GET/POST/PUT/DELETE 매핑 · Swagger  
> **환경**: Java 21 · Spring Boot 4.1.2 · Maven · DB 없음  
> 전체 정리는 [루트 README](../README.md), 다음 단계는 [study02](../study02/README.md)

## 목차

1. [실행 방법](#s1)
2. [프로젝트 구조와 설정](#s2)
3. [핵심 개념](#s3)
4. [코드 살펴보기](#s4)
5. [추가 개념: HTTP 기초](#s5)
6. [자주 겪는 오류](#s6)
7. [프론트 ↔ 백엔드 통신](#s7)

---

<a id="s1"></a>
## 1. 실행 방법

IntelliJ에서 `Study01Application`의 ▶ 버튼을 누르거나, `study01` 폴더에서 아래 명령을 실행합니다.

```bash
./mvnw spring-boot:run
```

| 주소 | 확인할 것 |
| :--- | :--- |
| `http://localhost:8080/api/get03` | `데이터 응답!!` 글자가 보이면 성공 |
| `http://localhost:8080/doc` | Swagger UI. POST·PUT·DELETE도 여기서 테스트 |

---

<a id="s2"></a>
## 2. 프로젝트 구조와 설정

<img src="spring_boot_setup_guide.jpg" alt="스프링 부트 초기 설정 4단계" width="100%">

```text
study01/
├── pom.xml                              라이브러리 목록 (Maven)
└── src/main/
    ├── java/com/korai/study01/
    │   ├── Study01Application.java      시작점
    │   ├── controller/                  StudyController01, 02
    │   └── study02/controller1/         StudyController1 (Swagger 설명 포함)
    └── resources/
        ├── application.properties       서버 설정
        └── static/                      브라우저에 그대로 전달되는 파일 (html, 이미지, pdf)
```

```properties
spring.application.name=study01
server.port=8080
springdoc.swagger-ui.path = /doc
```

* 컨트롤러는 반드시 **`Study01Application`이 있는 패키지나 그 하위**에 있어야 합니다. 스프링이 그 범위만 스캔하기 때문입니다.
* `static/upload/index.html`의 주소는 `/upload/index.html`입니다. 주소에 `static`은 쓰지 않습니다.

---

<a id="s3"></a>
## 3. 핵심 개념

### 서블릿과 스프링 비교

| | 서블릿 | 스프링 |
| :--- | :--- | :--- |
| 요청 연결 단위 | 보통 클래스 1개 = URL 1개 | **메서드 1개 = 요청 1개** |
| GET 처리 | `doGet()` 재정의 | `@GetMapping("/주소")` |
| 응답 작성 | `response.getWriter().write(...)` | `return` 값 |
| 객체 생성 | 서블릿 컨테이너(톰캣) | 스프링 컨테이너 |
| 서버 | 톰캣을 따로 설치·배포 | 톰캣이 내장되어 `main()`만 실행 |

스프링도 내부에서는 서블릿을 씁니다. **`DispatcherServlet`** 하나가 모든 요청을 받아 알맞은 컨트롤러 메서드로 나눠 줍니다.

```mermaid
flowchart LR
    B["브라우저"] --> T["내장 톰캣"] --> D["DispatcherServlet"]
    D -->|"URL + HTTP 메서드로 찾기"| C["컨트롤러 메서드"]
    C -->|"return 값"| D
    D --> B
```

### `@Controller`와 `@RestController`

| | `return "글자"`의 의미 | 용도 |
| :--- | :--- | :--- |
| `@Controller` | **화면 경로**로 해석하고 그 위치로 이동 | HTML 화면을 서버가 직접 줄 때 |
| `@Controller` + `@ResponseBody` | **데이터**로 응답 | 특정 메서드만 데이터를 줄 때 |
| `@RestController` | 모든 메서드가 **데이터**로 응답 | REST API (React와 통신) |

---

<a id="s4"></a>
## 4. 코드 살펴보기

실제로 호출했을 때의 결과입니다.

| 요청 | 클래스 | 결과 | 이유 |
| :--- | :--- | :---: | :--- |
| `GET /api/get01` | `StudyController01` | **404** | `/index.html`로 이동하는데, 실제 파일은 `static/upload/index.html`에 있음 |
| `GET /api/get02` | `StudyController01` | **404** | PC의 폴더 경로를 URL처럼 사용함 |
| `GET /api/get03` | `StudyController01` | 200 | `@ResponseBody`가 있어 글자 그대로 응답 |
| `POST /api/study02/post01` | `StudyController01` | **404** | `@ResponseBody`가 없어 `"Post매핑"`을 화면 경로로 해석 |
| `GET /api/study02/get01` | `StudyController02` | 200 | `@RestController` |
| `/api/study03/get01`, `post01`, `put01`, `delete01` | `StudyController1` | 200 | `@RestController` + 메서드별 매핑 |

**직접 고쳐 보기**

1. `get01()`이 `"/upload/index.html"`을 반환하게 바꾸면 "안녕" 화면이 나옵니다.
2. `post01()` 위에 `@ResponseBody`를 붙이면 `Post매핑` 글자가 응답됩니다.
3. `get02()`의 PDF는 `static/upload/`에 있으므로, 파일 시스템 경로가 아니라 `/upload/파일명.pdf`라는 **URL 경로**로 접근해야 합니다.

> **파일 경로와 URL 경로는 다릅니다.** `/Users/.../study01/src/main/resources`는 내 PC에서의 위치이고, 브라우저는 `http://localhost:8080` 뒤의 주소만 알 수 있습니다.

### Swagger 어노테이션

| 어노테이션 | 역할 |
| :--- | :--- |
| `@Tag(name, description)` | 컨트롤러 묶음의 이름과 설명 |
| `@Operation(summary, description)` | API 하나의 제목과 설명 |
| `@ApiResponse(responseCode, description)` | 응답 코드별 설명 |

동작에는 영향을 주지 않는 **설명서용** 어노테이션입니다.

---

<a id="s5"></a>
## 5. 추가 개념: HTTP 기초

### 요청과 응답의 생김새

```http
POST /api/hello HTTP/1.1          ← 메서드 + 주소
Host: localhost:8080              ← 헤더 (부가 정보)
Content-Type: text/plain          ← 본문의 형식

홍길동                             ← 본문 (Body)
```

```http
HTTP/1.1 200 OK                   ← 상태 코드
Content-Type: text/plain          ← 헤더

서버가 받은 내용: 홍길동            ← 본문
```

### HTTP 메서드

| 메서드 | 의미 | 본문 | 여러 번 보내면? |
| :--- | :--- | :---: | :--- |
| `GET` | 조회 | 안 씀 | 결과가 같음 |
| `POST` | 생성·처리 | 사용 | 보낸 만큼 새로 생길 수 있음 |
| `PUT` | 전체 수정 | 사용 | 결과가 같음 |
| `PATCH` | 일부 수정 | 사용 | 구현에 따라 다름 |
| `DELETE` | 삭제 | 보통 안 씀 | 삭제된 상태가 유지됨 |

여러 번 실행해도 서버의 상태가 같은 성질을 **멱등성**이라고 합니다. 버튼을 두 번 눌렀을 때 위험한 것은 멱등하지 않은 `POST`입니다.

### 상태 코드

| 범위 | 의미 | 자주 보는 코드 |
| :--- | :--- | :--- |
| 2xx | 성공 | 200 OK, 201 Created |
| 3xx | 이동 | 302 Found (`/doc`이 Swagger 화면으로 이동할 때) |
| 4xx | **요청**이 잘못됨 | 400 형식 오류, 401 로그인 필요, 403 권한 없음, 404 주소 없음, 405 메서드 다름 |
| 5xx | **서버**에서 오류 발생 | 500 → IntelliJ 콘솔의 예외부터 확인 |

---

<a id="s6"></a>
## 6. 자주 겪는 오류

| 증상 | 원인 | 해결 |
| :--- | :--- | :--- |
| 글자를 반환했는데 404 | `@Controller`에 `@ResponseBody`가 없음 | `@ResponseBody`를 붙이거나 `@RestController` 사용 |
| 주소창에 POST 주소를 넣었더니 405 | 주소창은 항상 GET | Swagger나 `fetch` 사용 |
| `Port 8080 was already in use` | 다른 서버가 켜져 있음 | 기존 서버 종료 또는 `server.port` 변경 |
| `Ambiguous mapping` | 메서드와 주소가 같은 매핑이 2개 | 하나의 주소 변경 |
| 새 컨트롤러가 404 | 메인 클래스의 패키지 밖에 있음 | 하위 패키지로 이동 후 재시작 |

---

<a id="s7"></a>
## 7. 프론트 ↔ 백엔드 통신

가장 단순한 형태부터 시작합니다. **화면의 입력값을 자바 메서드로 보내고, 반환값을 화면에 표시**합니다. 아래 두 파일은 연습용이라 저장소에는 없으니 직접 만들어 보세요.

```mermaid
sequenceDiagram
    participant H as hello.html
    participant C as HelloController
    H->>C: GET /api/hello?name=홍길동
    C-->>H: 홍길동님 안녕하세요!
    H->>C: POST /api/hello (본문: 홍길동)
    C-->>H: 서버가 받은 내용: 홍길동
```

### ① 백엔드: `controller/HelloController.java`

```java
package com.korai.study01.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    // GET: 주소 뒤 ?name=홍길동 을 받음
    @GetMapping("/api/hello")
    public String hello(@RequestParam String name) {
        return name + "님 안녕하세요!";
    }

    // POST: 본문(Body)에 담긴 글자를 그대로 받음
    @PostMapping("/api/hello")
    public String helloPost(@RequestBody String message) {
        return "서버가 받은 내용: " + message;
    }
}
```

### ② 프론트: `resources/static/hello.html`

```html
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <title>통신 연습</title>
</head>
<body>
    <input id="name" placeholder="이름">
    <button id="getBtn">GET으로 보내기</button>
    <button id="postBtn">POST로 보내기</button>
    <p id="result"></p>

    <script>
        const nameInput = document.querySelector("#name");
        const result = document.querySelector("#result");

        // 1. 주소(쿼리스트링)에 담아 보내기
        document.querySelector("#getBtn").onclick = async () => {
            const query = new URLSearchParams({ name: nameInput.value }); // 한글·특수문자 자동 인코딩
            const response = await fetch(`/api/hello?${query}`);
            result.textContent = await response.text();
        };

        // 2. 본문(Body)에 담아 보내기
        document.querySelector("#postBtn").onclick = async () => {
            const response = await fetch("/api/hello", {
                method: "POST",
                headers: { "Content-Type": "text/plain" },
                body: nameInput.value,
            });
            result.textContent = await response.text();
        };
    </script>
</body>
</html>
```

### ③ 실행

서버를 재시작하고 `http://localhost:8080/hello.html`에 접속합니다.

### 데이터가 이어지는 지점

| 프론트 | 백엔드 |
| :--- | :--- |
| `fetch("/api/hello?name=...")` | `@GetMapping("/api/hello")` + `@RequestParam String name` |
| `method: "POST"` | `@PostMapping` |
| `body: nameInput.value` | `@RequestBody String message` |
| `await response.text()` | 메서드의 `return` 값 |

* `fetch`는 응답을 기다려야 하므로 `await`를 붙입니다. 빠뜨리면 값 대신 `Promise`가 나옵니다.
* 이 예제는 HTML도 8080 서버가 주므로 **출처가 같아서 CORS 문제가 없습니다.** React(5173)처럼 출처가 다른 경우는 [study02](../study02/README.md#s6)에서 다룹니다.
* 글자 하나가 아니라 객체와 배열을 주고받으려면 JSON이 필요합니다. 역시 study02에서 이어집니다.
