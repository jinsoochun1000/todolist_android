# Role
당신은 .NET MAUI 및 모바일 아키텍처 전문가입니다. 
Android 타깃의 로컬 SQLite 기반 '초간단 TodoList 앱'을 개발하려고 합니다. 아래 명세와 제약 조건을 엄격히 준수하여 생략(`// TODO`, `...`) 없는 전체 소스 코드를 작성해 주세요.

# 1. 기술 스택 및 환경
- Target Framework: .NET 10 (또는 .NET 9) - `net10.0-android`
- UI Framework: .NET MAUI (XAML, Compiled Bindings `x:DataType` 필수 적용)
- MVVM: `CommunityToolkit.Mvvm` (`ObservableObject`, `[ObservableProperty]`, `[RelayCommand]`)
- Database: `sqlite-net-pcl` 및 `SQLitePCLRaw.bundle_green`

# 2. 데이터베이스 및 코드 컨벤션 (엄격 준수)
- 테이블 네이밍: `TB_` 접두사 및 대문자 스네이크 케이스 적용 (`[Table("TB_TODO_ITEM")]`)
- 컬럼 네이밍: `[Column("...")]` 어트리뷰트를 사용하여 대문자 식별자로 매핑
  - `ID` (PK, AutoIncrement)
  - `TITLE` (NotNull, MaxLength 200)
  - `IS_COMPLETED` (Boolean)
  - `CREATED_AT` (DateTime)
- DB 파일 경로: `FileSystem.AppDataDirectory` 내 `todo_local.db3`로 설정하고, Lazy Initialization 패턴으로 최초 DB 접근 시 비동기 테이블 생성(`CreateTableAsync`)이 보장되도록 구현할 것.

# 3. 핵심 기능 요구사항
- 할 일 추가: 상단 `Entry`와 추가 `Button`을 통해 새 항목 등록 (빈 문자열 입력 방지)
- 목록 조회: `CollectionView`를 사용하여 최신순 정렬 조회
- 완료 상태 토글: 항목 좌측 `CheckBox` 선택 시 DB 즉시 업데이트 및 텍스트 취소선(`TextDecorations="Strikethrough"`) 처리
- 할 일 삭제: 항목 우측 삭제 버튼(또는 `SwipeView`)을 통해 DB 및 UI 컬렉션에서 즉시 제거
- 초기 로딩: 페이지 진입 시(`OnAppearing` 또는 생성자 초기화) 저장된 목록 자동 로드

# 4. 출력 산출물 (전체 코드 제공)
1. `.csproj`에 추가해야 할 NuGet 패키지 목록 및 버전
2. `Models/TodoItem.cs` (SQLite 매핑 어트리뷰트 포함)
3. `Services/ITodoRepository.cs` 및 `Services/TodoRepository.cs` (비동기 CRUD 메서드)
4. `ViewModels/TodoViewModel.cs` (`ObservableCollection`, 상태 프로퍼티, 비동기 커맨드)
5. `Views/MainPage.xaml` 및 `Views/MainPage.xaml.cs` (`x:DataType` 바인딩 및 라이프사이클 연동)
6. `MauiProgram.cs` (Repository, ViewModel, Page의 Singleton DI 등록)