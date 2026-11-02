당신은 Android 네이티브 개발 전문가입니다.
Android 로컬 SQLite(Room)를 기반으로 동작하는 '초간단 TodoList 앱'을 개발하고자 합니다.
추가 수정 없이 바로 빌드 가능한 전체 코드를 작성해 주세요.

1. 기술 스택
- Language: Kotlin
- Architecture: MVVM (ViewModel, StateFlow 또는 LiveData)
- UI: Jetpack Compose (또는 XML View 중 가장 간결한 방식)
- Database: Room Database (SQLite 추상화 계층)

2. 필수 기능
- Todo 항목 입력 및 추가
- Todo 목록 표시 (LazyColumn)
- 완료 여부 체크박스 토글 (완료 시 취소선)
- 항목 삭제 기능
- 앱 재실행 시 데이터 유지

3. 출력 요구사항
- build.gradle.kts (Room 및 KSP/Kapt 의존성 설정)
- Entity: TodoEntity.kt
- DAO: TodoDao.kt (Insert, Update, Delete, GetAll Flow)
- Database: AppDatabase.kt
- Repository & ViewModel: TodoViewModel.kt
- UI: TodoScreen.kt (입력창, 리스트 아이템 컴포넌트)
- MainActivity.kt 설정 코드

모든 파일의 패키지 경로와 전체 코드를 누락 없이 제공해 주세요.