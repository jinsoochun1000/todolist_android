# Role
당신은 Android Native(Kotlin) 개발 전문가입니다.
외부 ORM 라이브러리(Room 등)를 사용하지 않고, 안드로이드 기본 내장 `SQLiteOpenHelper`를 직접 사용하여 동작하는 '초간단 TodoList 앱'을 작성해 주세요. 모든 코드는 생략 없이 즉시 빌드 가능해야 합니다.

# 1. 기술 스택
- Language: Kotlin
- UI: Jetpack Compose (Material 3)
- Database: `android.database.sqlite.SQLiteOpenHelper` (Raw SQL 및 `ContentValues` 활용)
- Concurrency: Kotlin Coroutines (`Dispatchers.IO`를 사용하여 메인 스레드 블로킹 방지)

# 2. DB 스키마 및 SQL 규칙 (엄격 준수)
- DB 파일명: `todo_native.db` (버전 1)
- 테이블명 및 모든 컬럼 식별자는 대문자 스네이크 케이스로 작성할 것:
  ```sql
  CREATE TABLE TB_TODO_ITEM (
      ID INTEGER PRIMARY KEY AUTOINCREMENT,
      TITLE TEXT NOT NULL,
      IS_COMPLETED INTEGER NOT NULL DEFAULT 0,
      CREATED_AT INTEGER NOT NULL
  )