# 🍃 study02 — REST API와 JSON 변환

> **배우는 것**: `@RequestMapping`으로 주소 묶기 · `List`와 `Map`이 JSON으로 바뀌는 과정 · REST 주소 설계  
> **환경**: Java 21 · Spring Boot 4.1.2 · Maven · DB 없음  
> 이전 [study01](../study01/README.md) · 전체 정리 [루트 README](../README.md) · 다음 [study03](../study03/README.md)

## 목차

1. [실행 방법과 API 목록](#s1)
2. [핵심 개념: JSON 자동 변환](#s2)
3. [코드 살펴보기](#s3)
4. [추가 개념: REST 설계](#s4)
5. [자주 겪는 오류](#s5)
6. [프론트 ↔ 백엔드 통신](#s6)

---

<a id="s1"></a>
## 1. 실행 방법과 API 목록

```bash
./mvnw spring-boot:run
```

Swagger 주소는 `http://localhost:8080/doc`입니다.

| 메서드 | 주소 | 응답 |
| :--- | :--- | :--- |
| `GET` | `/api/study/a` | `get요청 11` |
| `POST` | `/api/study/b` | `Post요청 11` |
| `DELETE` | `/api/study/c` | `Delete요청` |
| `PUT` | `/api/study/d` | `Put리턴!` |
| `GET` | `/api/study2/list` | `["사과","바나나","포도"]` |
| `GET` | `/api/study2/map` | `{"name":"홍길동","age":25,"isStudent":true}` |
| `GET` | `/api/study2/list-map` | `[{"name":"김철수","id":1},{"name":"이영희","id":2}]` |

---

<a id="s2"></a>
## 2. 핵심 개념: JSON 자동 변환

자바 객체는 자바 안에서만 쓸 수 있고, JavaScript 객체도 마찬가지입니다. 둘 다 이해하는 **글자 형식**이 JSON입니다.

```mermaid
flowchart LR
    J["자바 객체<br/>List, Map, DTO"] -->|"직렬화 (Jackson)"| S["JSON 글자"]
    S -->|"response.json()"| F["JS 객체·배열"]
    F -->|"JSON.stringify()"| S2["JSON 글자"]
    S2 -->|"역직렬화 (@RequestBody)"| J
```

`@RestController`의 메서드가 객체를 반환하면 스프링이 **Jackson** 라이브러리로 JSON을 만들어 줍니다.

| 자바 | JSON | JavaScript |
| :--- | :--- | :--- |
| `List<String>` | `["사과", "포도"]` | 배열 → `data[0]`, `data.map()` |
| `Map<String, Object>` | `{"name": "홍길동"}` | 객체 → `data.name` |
| `List<Map<String, Object>>` | `[{...}, {...}]` | 객체 배열 → `data[0].name` |
| `int`, `boolean`, `null` | `25`, `true`, `null` | 숫자, 불리언, null |

> JSON의 키와 글자는 반드시 **큰따옴표**로 감싸야 하고, 마지막 쉼표와 주석은 쓸 수 없습니다.

---

<a id="s3"></a>
## 3. 코드 살펴보기

### `@RequestMapping`으로 공통 주소 묶기

```java
@RequestMapping("/api/study")   // 공통 앞부분
@RestController
public class StudyController1 {

    @GetMapping("/a")           // 최종 주소: GET /api/study/a
    public String get01() { return "get요청 11"; }
}
```

### `Map` 키의 순서

`/list-map`은 `id`를 먼저 넣었는데 `name`이 먼저 나옵니다. `HashMap`은 **넣은 순서를 보장하지 않기** 때문입니다. 순서가 중요하면 `LinkedHashMap`을 씁니다. JSON 객체는 키 이름으로 꺼내 쓰므로 프론트에서는 보통 문제가 되지 않습니다.

### `Map` 대신 DTO를 쓰는 이유

| | `Map<String, Object>` | DTO 클래스 |
| :--- | :--- | :--- |
| 키 오타 | 실행해 봐야 앎 | 컴파일 오류로 바로 앎 |
| 타입 | 꺼낼 때마다 형변환 | 필드에 고정 |
| Swagger 문서 | 어떤 값이 오는지 안 보임 | 필드 목록이 보임 |
| 어울리는 곳 | 간단한 실습, 임시 응답 | 실제 API |

study03부터는 `CustomerCreateRequest` 같은 DTO를 사용합니다.

---

<a id="s4"></a>
## 4. 추가 개념: REST 설계

**주소에는 대상(명사)을, 동작은 HTTP 메서드로** 표현합니다.

| 하고 싶은 일 | ❌ 동사를 쓴 주소 | ✅ REST 방식 |
| :--- | :--- | :--- |
| 목록 조회 | `GET /getStudents` | `GET /api/students` |
| 한 명 조회 | `GET /getStudent?id=1` | `GET /api/students/1` |
| 등록 | `POST /addStudent` | `POST /api/students` |
| 전체 수정 | `POST /updateStudent` | `PUT /api/students/1` |
| 일부 수정 | `POST /changeName` | `PATCH /api/students/1` |
| 삭제 | `GET /deleteStudent?id=1` | `DELETE /api/students/1` |

* 이름은 **복수형**, 단어 사이는 하이픈(`/order-items`)을 주로 씁니다.
* 소속 관계는 이어서 씁니다: `/api/customers/1/coupons` (1번 고객의 쿠폰들)
* 검색·정렬·페이징은 쿼리스트링으로 보냅니다: `/api/students?keyword=홍&page=1`
* **GET으로 데이터를 바꾸면 안 됩니다.** 브라우저나 검색 로봇이 주소를 미리 열어 보는 것만으로 데이터가 지워질 수 있습니다.

---

<a id="s5"></a>
## 5. 자주 겪는 오류

| 상태 코드 | 원인 | 확인할 것 |
| :--- | :--- | :--- |
| 404 | 주소가 다름 | `@RequestMapping`과 `@GetMapping`을 합친 주소 |
| 405 | 주소는 맞지만 메서드가 다름 | `GET /api/study/b`처럼 POST용 주소를 GET으로 호출 |
| 415 | `Content-Type`이 `application/json`이 아님 | `fetch`의 `headers` |
| 400 | JSON 문법 오류, 타입 불일치 | 개발자 도구 Network 탭의 Payload |

---

<a id="s6"></a>
## 6. 프론트 ↔ 백엔드 통신

이번에는 **React(5173)가 가진 객체와 배열을 스프링(8080)으로** 보냅니다. 아래 코드는 연습용이라 저장소에는 없습니다.

### ① 백엔드: `controller/StudyController3.java`

```java
package com.korai.study02.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:5173") // React 개발 서버의 요청 허용
@RequestMapping("/api/study3")
@RestController
public class StudyController3 {

    // JSON 객체 {...} → Map
    @PostMapping("/map")
    public Map<String, Object> receiveMap(@RequestBody Map<String, Object> body) {
        System.out.println("이름: " + body.get("name"));
        return Map.of("received", body);
    }

    // JSON 배열 [...] → List
    @PostMapping("/list")
    public Map<String, Object> receiveList(@RequestBody List<String> fruits) {
        return Map.of("count", fruits.size(), "fruits", fruits);
    }
}
```

### ② 프론트: 보내기

```js
// 객체 보내기 → @RequestBody Map
const sendUser = async () => {
  const user = { name: "홍길동", age: 25 };

  const response = await fetch("http://localhost:8080/api/study3/map", {
    method: "POST",
    headers: { "Content-Type": "application/json" }, // "JSON을 보낸다"는 표시
    body: JSON.stringify(user),                      // JS 객체 → JSON 글자
  });

  const data = await response.json();                // JSON 글자 → JS 객체
  console.log(data.received.name);                   // 홍길동
};
```

배열을 보낼 때는 주소와 `body`만 바뀝니다.

```js
fetch("http://localhost:8080/api/study3/list", {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify(["사과", "포도"]),
})
  .then((response) => response.json())
  .then((data) => console.log(data)); // { count: 2, fruits: ["사과", "포도"] }
```

### ③ 프론트: 받아서 화면에 그리기

아래 예제는 이미 있는 `/api/study2/list-map`을 호출합니다. 5173에서 호출하려면 `StudyController2`에도 `@CrossOrigin`을 붙여야 합니다.

```jsx
import { useEffect, useState } from "react";

export default function UserList() {
  const [users, setUsers] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/study2/list-map")
      .then((response) => response.json())
      .then((data) => setUsers(data));
  }, []); // [] = 화면이 처음 나타날 때 한 번만 실행

  return (
    <ul>
      {users.map((user) => (
        <li key={user.id}>{user.name}</li>
      ))}
    </ul>
  );
}
```

### CORS란?

브라우저는 **출처(프로토콜 + 호스트 + 포트)가 다른 서버의 응답을 스크립트가 읽지 못하게** 막습니다. `http://localhost:5173`과 `http://localhost:8080`은 포트가 달라 서로 다른 출처입니다.

* 서버가 "이 출처는 괜찮다"는 헤더(`Access-Control-Allow-Origin`)를 응답에 넣어 주면 풀립니다. `@CrossOrigin`이 그 일을 합니다.
* 브라우저의 규칙이므로 Swagger나 Postman에서는 잘 되고 React에서만 실패할 수 있습니다.

### 꼭 기억할 것

| 빠뜨린 것 | 결과 |
| :--- | :--- |
| `JSON.stringify()` | `[object Object]`라는 글자가 전송되어 400 |
| `Content-Type` 헤더 | 415 |
| `@RequestBody` | 본문을 읽지 못함 |
| `@CrossOrigin` | 콘솔에 `blocked by CORS policy` |

DTO로 받아 DB까지 저장하는 과정은 [study03](../study03/README.md#s7)에서 이어집니다.
