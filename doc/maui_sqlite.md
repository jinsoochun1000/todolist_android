당신은 모바일 앱 아키텍처 및 .NET MAUI 전문가입니다.
Android 환경에서 로컬 SQLite를 기반으로 동작하는 '초간단 TodoList 앱'을 개발하고자 합니다.
누락 없는 완벽한 소스 코드와 프로젝트 파일 설정을 단계별로 작성해 주세요.

1. 기술 스택 및 라이브러리
- 프레임워크: .NET MAUI (.NET 8 또는 .NET 9)
- 타깃 플랫폼: Android
- 로컬 DB: sqlite-net-pcl (또는 Microsoft.EntityFrameworkCore.Sqlite)
- 아키텍처: MVVM 패턴 (CommunityToolkit.Mvvm 활용)

2. 주요 기능 및 요구사항
- 할 일 등록: 텍스트 입력창 및 추가 버튼
- 할 일 목록 조회: 등록된 할 일 목록(완료 여부 체크박스, 텍스트, 삭제 버튼)
- 완료 상태 토글: 체크박스 클릭 시 DB 업데이트 및 취소선 표시
- 할 일 삭제: 항목별 삭제 버튼 지원
- 데이터 영속성: 앱 재실행 시 SQLite에 저장된 할 일 목록 정상 로드

3. 출력 요구사항
- 프로젝트 설정: 필수 NuGet 패키지 목록 및 .csproj 설정 예시
- Model: TodoItem.cs (Id, Title, IsCompleted, CreatedAt 등)
- Service/Database: LocalDbService.cs (테이블 초기화, CRUD 비동기 메서드)
- ViewModel: TodoViewModel.cs (ObservableProperty, RelayCommand, ObservableCollection)
- View: MainPage.xaml 및 MainPage.xaml.cs (데이터 바인딩 및 이벤트 처리)
- DI 등록: MauiProgram.cs 내 서비스 및 뷰/뷰모델 의존성 주입 코드

초보자도 따라 할 수 있도록 파일 경로와 함께 전체 코드를 제공해 주세요.