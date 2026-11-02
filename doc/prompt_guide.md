**빌드 및 에이전트 활용 팁**
* **Android Studio 초기 프로젝트 생성**: Android Studio에서 **New Project -> Empty Activity** (기본값이 Kotlin + Jetpack Compose 템플릿입니다)로 빈 프로젝트를 만든 뒤, 프로젝트 폴더를 Cursor나 Claude Code로 열어 프롬프트를 실행하면 가장 깔끔하게 적용됩니다.
* **버전 카탈로그(`libs.versions.toml`) 충돌 방지**: 최신 Android Studio는 `libs.versions.toml`을 기본으로 사용하므로, 에이전트에게 명령할 때 *"현재 프로젝트의 `gradle/libs.versions.toml`과 `app/build.gradle.kts` 파일을 먼저 읽고, 기존 Kotlin 버전에 맞는 KSP 및 Room 버전을 추가해 줘"*라고 한 줄 덧붙이면 버전 불일치로 인한 Gradle Sync 에러를 한 번에 피할 수 있습니다.

혹시 UI 구성 방식(Jetpack Compose 대신 전통적인 XML 레이아웃 선호 등)이나 추가하고 싶은 항목(마감일, 중요도 표시 등)이 있다면 알려주세요. 바로 프롬프트에 반영해 드리겠습니다.