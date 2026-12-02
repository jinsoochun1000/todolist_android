# iDEA — Android TodoList

할 일(아이디어)을 입력하고, 완료 표시하고, 삭제하는 단순한 Android 앱입니다.
데이터는 기기 내부 SQLite(Room)에만 저장되며 서버나 네트워크를 사용하지 않습니다.

- 패키지: `com.tkinfo.todolist`
- 화면 제목: `iDEA` (런처 앱 이름은 `todolist`)
- 구조: Kotlin + Jetpack Compose(Material 3) + MVVM + Room

---

## 1. 개발 환경

| 항목 | 버전 / 값 | 정의 위치 |
|---|---|---|
| Gradle | 9.6.0 (Wrapper) | `gradle/wrapper/gradle-wrapper.properties` |
| Android Gradle Plugin | 9.4.1 | `gradle/libs.versions.toml` |
| Kotlin (Compose 컴파일러 플러그인) | 2.2.10 | `gradle/libs.versions.toml` |
| KSP | 2.2.10-2.0.2 | `gradle/libs.versions.toml` |
| JDK (Gradle 실행) | 21 | `gradle.properties` → `org.gradle.java.home` |
| Java 소스/타깃 호환성 | 11 | `app/build.gradle.kts` |
| compileSdk / targetSdk | 37 | `app/build.gradle.kts` |
| minSdk | 24 (Android 7.0) | `app/build.gradle.kts` |

> AGP 9부터 Kotlin 지원이 AGP에 내장되어 있어 `org.jetbrains.kotlin.android` 플러그인을 따로 적용하지 않습니다.
> 모듈에는 `android.application`, `kotlin.compose`, `ksp` 세 플러그인만 적용되어 있습니다.

### JDK 경로 주의

`gradle.properties`에 개발자 PC의 JDK 경로가 고정되어 있습니다.

```properties
org.gradle.java.home=C:/Program Files/Eclipse Adoptium/jdk-21.0.12.101-hotspot
```

다른 PC에서 빌드할 때 이 경로가 없으면 Gradle이 시작되지 않습니다. 둘 중 하나로 해결하세요.

- 이 줄을 지우고, 각자의 `~/.gradle/gradle.properties`(Git에 올라가지 않음)에 자기 JDK 경로를 적는다. **(권장)**
- Android Studio의 *Settings → Build Tools → Gradle → Gradle JDK*에서 JDK 21을 지정한다.

`local.properties`(Android SDK 경로)는 `.gitignore` 대상이므로 Android Studio로 처음 열면 자동 생성됩니다.

---

## 2. 빌드와 실행

Android Studio에서 프로젝트 루트를 열고 Gradle Sync 후 `app` 구성을 실행하면 됩니다.
명령줄에서는 다음과 같습니다 (Windows는 `gradlew.bat`).

```bash
./gradlew assembleDebug          # 디버그 APK 빌드 → app/build/outputs/apk/debug/
./gradlew installDebug           # 연결된 기기/에뮬레이터에 설치
./gradlew assembleRelease        # 릴리스 빌드 (R8 최적화 적용, 서명 설정은 없음)
./gradlew test                   # 단위 테스트 (JVM)
./gradlew connectedAndroidTest   # 계측 테스트 (기기 필요)
```

릴리스 빌드에는 `optimization { enable = true }`로 R8 축소/난독화가 켜져 있으며, 추가 keep 규칙은
`app/src/main/keepRules/rules.keep`에 작성합니다. 서명 설정(`signingConfigs`)은 아직 없으므로
배포용 APK/AAB를 만들려면 키스토어를 별도로 구성해야 합니다. 키스토어(`*.jks`, `*.keystore`)는 `.gitignore`에 포함되어 있으니 저장소에 올리지 마세요.

---

## 3. 폴더 구조

```
todolist_android/
├─ app/                              # 유일한 앱 모듈 (:app)
│  ├─ build.gradle.kts               # 모듈 빌드 설정, 의존성
│  └─ src/
│     ├─ main/
│     │  ├─ AndroidManifest.xml
│     │  ├─ keepRules/rules.keep     # R8 keep 규칙
│     │  ├─ java/com/tkinfo/todolist/
│     │  │  ├─ MainActivity.kt       # 진입점, ViewModel 생성 및 Compose 화면 연결
│     │  │  ├─ data/                 # 데이터 계층 (Room)
│     │  │  │  ├─ TodoEntity.kt      # 테이블 정의
│     │  │  │  ├─ TodoDao.kt         # 조회/추가/수정/삭제 쿼리
│     │  │  │  ├─ AppDatabase.kt     # DB 싱글톤
│     │  │  │  └─ TodoRepository.kt  # DAO 래퍼, 입력값 정리
│     │  │  └─ ui/                   # 화면 계층 (Compose)
│     │  │     ├─ TodoScreen.kt      # 메인 화면, 항목 컴포넌트
│     │  │     ├─ TodoViewModel.kt   # 상태 관리 + ViewModel Factory
│     │  │     └─ theme/             # Color / Theme / Type
│     │  └─ res/                     # 아이콘, 문자열, 테마, 백업 규칙
│     ├─ test/                       # JVM 단위 테스트 (템플릿 예제만 있음)
│     └─ androidTest/                # 계측 테스트 (템플릿 예제만 있음)
├─ gradle/
│  ├─ libs.versions.toml             # 버전 카탈로그 (모든 라이브러리 버전은 여기서 관리)
│  └─ wrapper/                       # Gradle Wrapper
├─ doc/                              # 개발 과정 문서 (아래 7절 참고)
├─ android/                          # .gitignore 하나만 있는 빈 폴더 (빌드에 사용 안 됨)
├─ build.gradle.kts                  # 루트 빌드 파일 (플러그인 선언만)
├─ settings.gradle.kts               # 저장소, 모듈 포함 설정
└─ gradle.properties                 # Gradle 전역 옵션
```

---

## 4. 아키텍처

단방향 데이터 흐름의 MVVM 구조입니다. 화면은 DB를 직접 건드리지 않고, DB 변경이 `Flow`를 통해 자동으로 화면에 반영됩니다.

```
TodoScreen (Compose)
   │  사용자 동작: addTodo / toggleTodo / deleteTodo
   ▼
TodoViewModel ──(viewModelScope.launch)──▶ TodoRepository ──▶ TodoDao ──▶ SQLite (todo_database)
   ▲                                                                          │
   └──── todoList: StateFlow<List<TodoEntity>> ◀── Flow (테이블 변경 시 자동 재조회) ◀┘
```

### 계층별 역할

**`data/TodoEntity.kt`** — 테이블 `todos`

| 필드 | 타입 | 설명 |
|---|---|---|
| `id` | `Long` | PK, 자동 증가 |
| `title` | `String` | 내용 |
| `isCompleted` | `Boolean` | 완료 여부 (기본 `false`) |
| `createdAt` | `Long` | 생성 시각 epoch ms (기본 현재 시각) |

**`data/TodoDao.kt`**
- `getAllTodos(): Flow<List<TodoEntity>>` — `ORDER BY id DESC`, 즉 최신 항목이 맨 위
- `insertTodo` / `updateTodo` / `deleteTodo` — 모두 `suspend` 함수

**`data/AppDatabase.kt`**
- DB 파일명 `todo_database`, 스키마 `version = 1`, `exportSchema = false`
- `@Volatile` + `synchronized`로 구현한 싱글톤 (`AppDatabase.getDatabase(context)`)

**`data/TodoRepository.kt`**
- `insert(title)`에서 빈 문자열을 거르고 앞뒤 공백을 제거(`trim`)

**`ui/TodoViewModel.kt`**
- `AndroidViewModel`을 상속하며, `init`에서 DB와 Repository를 직접 생성 (DI 프레임워크 없음)
- `todoList`는 `stateIn(WhileSubscribed(5000))`로 변환한 `StateFlow` — 화면 회전 등 5초 이내 재구독 시 쿼리를 다시 시작하지 않음
- `toggleTodo`는 `copy(isCompleted = !isCompleted)`로 새 객체를 만들어 `update`
- `TodoViewModelFactory`는 `Application`을 넘겨주기 위한 Factory이며 `MainActivity`에서 `by viewModels { ... }`로 사용

**`ui/TodoScreen.kt`**
- 상단바: 제목 `iDEA`, 회색 배경, 새로고침 버튼
- 입력창(라벨 `까묵`) + 등록 버튼. 키보드의 완료(Done) 키로도 등록되며, 등록 후 입력창 비우기 → 키보드 숨김 → 목록 맨 위로 스크롤
- 목록: `PullToRefreshBox` 안의 `LazyColumn`, 항목 key는 `id`
- 목록이 비면 안내 문구 표시
- `TodoItem`: 체크박스, 제목(최대 2줄, 완료 시 취소선과 흐린 색), 삭제 버튼

### 새로고침 동작에 대해

DB 변경은 `Flow`로 이미 실시간 반영되므로, 새로고침 버튼과 당겨서 새로고침은 **데이터를 다시 읽지 않습니다.**
목록을 맨 위로 스크롤하고 0.5초 동안 로딩 표시를 보여 주는 UI 동작입니다.
또한 `LaunchedEffect(todoList)`가 목록 첫 항목의 `id` 변화를 감지해, 새 항목이 추가되면 자동으로 맨 위로 스크롤합니다
(배경은 `doc/버그수정_261102_1109.md` 참고).

---

## 5. 자주 하는 변경 작업

### 의존성 추가 / 버전 변경
1. `gradle/libs.versions.toml`의 `[versions]`, `[libraries]`(또는 `[plugins]`)에 항목 추가
2. `app/build.gradle.kts`에서 `implementation(libs.xxx)` 형식으로 참조
3. Compose 라이브러리는 BOM(`composeBom`)이 버전을 관리하므로 개별 버전을 적지 않습니다.

Kotlin 버전을 올릴 때는 KSP 버전(`<kotlin 버전>-<ksp 버전>` 형식)도 반드시 함께 맞춰야 합니다.

### DB 스키마 변경 (컬럼 추가 등)
현재 마이그레이션 코드가 없습니다. `TodoEntity`만 고치고 `version`을 올리지 않으면,
이미 설치된 앱에서 실행 시 `IllegalStateException`(스키마 불일치)으로 종료됩니다.

1. `TodoEntity`에 필드 추가
2. `AppDatabase`의 `version`을 2로 증가
3. `Migration(1, 2)`을 작성해 `Room.databaseBuilder(...).addMigrations(...)`에 등록
   - 개발 중 데이터 보존이 필요 없다면 `.fallbackToDestructiveMigration(dropAllTables = true)`로 대신할 수 있으나, 기존 데이터가 모두 삭제됩니다.
4. 스키마 이력을 관리하려면 `exportSchema = true`로 바꾸고 KSP 인자 `room.schemaLocation`을 지정합니다.

### 새 기능(예: 항목 수정) 추가 순서
`TodoDao`에 쿼리 추가 → `TodoRepository`에 메서드 추가 → `TodoViewModel`에 `viewModelScope.launch`로 감싼 함수 추가 → `TodoScreen`/`TodoItem`에서 호출.
화면에서 Repository나 DAO를 직접 호출하지 않습니다.

### 문구, 색상 변경
- 화면 문구(`iDEA`, `까묵`, 빈 목록 안내 등)는 현재 `TodoScreen.kt`에 하드코딩되어 있습니다. 다국어가 필요하면 `res/values/strings.xml`로 옮기세요.
- 상단바 색은 `TodoScreen.kt`의 `TopAppBarDefaults.topAppBarColors`, 앱 전체 색 구성은 `ui/theme/`에서 변경합니다.
- 테마는 Android 12 이상에서 동적 색상(Material You)을 사용합니다.

---

## 6. 알아 둘 점

- **백업**: `AndroidManifest.xml`의 `allowBackup="true"`로 인해 DB가 Google 클라우드 백업 및 기기 간 이전 대상이 됩니다. `res/xml/backup_rules.xml`과 `data_extraction_rules.xml`은 템플릿 기본값(내용이 모두 주석 처리됨)입니다. 개인 데이터를 백업에서 빼려면 이 두 파일에 `database` 도메인 제외 규칙을 넣으세요.
- **권한**: 별도 권한을 요청하지 않습니다 (인터넷 권한도 없음).
- **테스트**: `test/`, `androidTest/`에는 템플릿 예제 테스트만 있고, 실제 기능 테스트는 아직 없습니다. DAO 테스트는 `Room.inMemoryDatabaseBuilder`를 사용한 계측 테스트로 작성하는 것을 권장합니다.
- **`android/` 폴더**: `.gitignore` 파일만 있고 `settings.gradle.kts`에 포함되어 있지 않아 빌드와 무관합니다.

---

## 7. `doc/` 폴더

이 앱은 AI 코딩 에이전트에 프롬프트를 주어 만들었습니다. `doc/`에는 그 과정의 기록이 있습니다.

| 파일 | 내용 |
|---|---|
| `prompt.md` | 이 앱을 생성할 때 사용한 프롬프트 (Kotlin + Room + Compose) |
| `prompt_guide.md` | 에이전트로 프로젝트를 만들 때의 팁 (버전 카탈로그 충돌 방지 등) |
| `버그수정_261102_1109.md` | 등록 후 새 항목이 화면 밖에 숨는 문제와 자동 스크롤 수정 보고서 |
| `kotlin_jetpack_compose_room.md` | 같은 앱의 변형 프롬프트 — 테이블/컬럼 대문자 네이밍(`TB_TODO_ITEM`) 규칙 적용판 |
| `kotlin_sqliteopenhelper.md` | 변형 프롬프트 — Room 없이 `SQLiteOpenHelper` 직접 사용 |
| `maui_sqlite.md`, `sqlite_net_pcl.md`, `efcore_sqlite.md` | .NET MAUI로 같은 앱을 만드는 비교용 프롬프트 |

> 현재 코드는 `prompt.md` 기준입니다. 테이블명은 `todos`, 컬럼명은 필드명 그대로이며,
> `kotlin_jetpack_compose_room.md`의 대문자 네이밍 규칙은 적용되어 있지 않습니다.
