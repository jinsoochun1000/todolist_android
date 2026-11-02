# Role
당신은 .NET MAUI 및 Entity Framework Core 아키텍처 전문가입니다.
Android 환경에서 `Microsoft.EntityFrameworkCore.Sqlite`를 사용하는 로컬 TodoList 앱의 전체 코드를 작성해 주세요. 모든 코드는 생략 없이 즉시 빌드 가능해야 합니다.

# 1. 기술 스택
- Framework: .NET MAUI (`net10.0-android`)
- ORM: `Microsoft.EntityFrameworkCore.Sqlite`
- MVVM: `CommunityToolkit.Mvvm`

# 2. 아키텍처 및 DB 설계 규칙
- 테이블명: `TB_TODO_ITEM` (Fluent API `OnModelCreating`에서 명시적 매핑)
- 컬럼명: `ID` (PK), `TITLE` (Required), `IS_COMPLETED`, `CREATED_AT` 모두 대문자 식별자로 매핑
- 초기화: 앱 시작 시 `MauiProgram.cs` 또는 서비스 초기화 단계에서 `dbContext.Database.EnsureCreatedAsync()`를 호출하여 로컬 SQLite 파일(`FileSystem.AppDataDirectory/todo_ef.db3`)과 스키마가 자동 생성되도록 구성
- DI 생명주기: `AddDbContextFactory<AppDbContext>` 또는 Scoped/Transient 전략을 활용하여 UI 스레드 충돌 방지

# 3. 산출물 구성
1. NuGet 패키지 설치 명령어 (`dotnet add package ...`)
2. `Domain/TodoItem.cs` (순수 POCO 엔티티)
3. `Data/AppDbContext.cs` (SQLite 연결 문자열 구성 및 `OnModelCreating` 대문자 테이블/컬럼 매핑)
4. `ViewModels/MainViewModel.cs` (비동기 CRUD 및 `ObservableCollection` 동기화)
5. `Views/MainPage.xaml` & `MainPage.xaml.cs` (`x:DataType` 컴파일 바인딩 적용, 체크박스 토글 시 DB 반영)
6. `MauiProgram.cs` (전체 DI 구성 및 DB 초기화 루틴)