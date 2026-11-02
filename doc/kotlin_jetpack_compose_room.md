# Role
당신은 Android Native(Kotlin) 및 아키텍처 전문가입니다.
로컬 SQLite(Room)를 기반으로 동작하는 '초간단 TodoList 앱'을 개발하려고 합니다. 아래 명세와 제약 조건을 엄격히 준수하여 생략(`// TODO`, `...`) 없는 전체 소스 코드를 작성해 주세요.

# 1. 기술 스택 및 환경
- Language: Kotlin
- UI Framework: Jetpack Compose (Material 3 적용)
- Architecture: MVVM (ViewModel + Kotlin Coroutines + StateFlow)
- Database: Room Persistence Library (SQLite 추상화 레이어, KSP 플러그인 사용)

# 2. 데이터베이스 및 네이밍 컨벤션 (엄격 준수)
- 테이블 네이밍: `TB_` 접두사 및 대문자 스네이크 케이스 적용 (`@Entity(tableName = "TB_TODO_ITEM")`)
- 컬럼 네이밍: `@ColumnInfo(name = "...")` 어트리뷰트를 사용하여 대문자 식별자로 매핑
  - `ID` (Long, PrimaryKey, autoGenerate = true)
  - `TITLE` (String, NotNull)
  - `IS_COMPLETED` (Boolean, 기본값 false)
  - `CREATED_AT` (Long, System.currentTimeMillis() 타임스탬프)
- DB 파일명: `todo_local.db`

# 3. 핵심 기능 요구사항
- 할 일 추가: 상단 `OutlinedTextField`와 추가 `Button`으로 새 항목 등록 (빈 문자열 입력 방지 및 등록 후 입력창 초기화)
- 목록 조회: `LazyColumn`을 사용하여 `ID` 역순(최신순) 정렬 조회, Room DAO에서 `Flow<List<TodoEntity>>`로 반환하여 실시간 UI 반영
- 완료 상태 토글: 항목 좌측 `Checkbox` 클릭 시 DB 즉시 업데이트 및 완료된 항목 텍스트에 취소선(`TextDecoration.LineThrough`) 적용
- 할 일 삭제: 항목 우측 휴지통 `IconButton` 클릭 시 DB에서 즉시 삭제

# 4. 출력 산출물 (패키지 경로 포함 전체 코드 제공)
1. `build.gradle.kts (Module: app)` (Room, KSP, Lifecycle, Compose 필수 의존성 및 플러그인 설정)
2. `data/TodoEntity.kt` (`@Entity`, `@ColumnInfo` 대문자 매핑 포함)
3. `data/TodoDao.kt` (`@Dao` 인터페이스 - 조회 Flow, 추가, 수정, 삭제 `suspend` 함수)
4. `data/AppDatabase.kt` (`@Database` 추상 클래스 및 Singleton 인스턴스 생성 로직)
5. `ui/TodoViewModel.kt` (`StateFlow` 변환, 비동기 CRUD 처리 및 `ViewModelProvider.Factory` 구현)
6. `ui/TodoScreen.kt` (Compose UI 전체 레이아웃 및 아이템 컴포넌트)
7. `MainActivity.kt` (DB 초기화 및 ViewModel 주입, 화면 연결)