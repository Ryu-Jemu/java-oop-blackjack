# java-oop-blackjack

- **한 줄 요약**: 덱·딜러·플레이어·규칙 8개 클래스 책임 분리를 적용한 객체지향 콘솔 블랙잭
- **수행 시기 / 형태**: `2023.12` · 프로그램설계방법론 2인 팀 프로젝트 (후속 7클래스 Swing GUI 확장본과 계보를 구분한 순수 Java 객체지향 8클래스 핵심 도메인 아카이브)
- **핵심 스택**: `Java SE` · `JDK CLI`

## 실행 화면 및 동작 검증

<img src="docs/images/blackjack-console-run.svg" width="820" alt="JDK 21 환경에서 실제 컴파일 및 실행한 Java 콘솔 블랙잭 라운드 화면" />

## 내 역할 및 수행 작업
- **역할**: 2인 팀 공동 도메인 모델링 및 카드 무중복 추출·딜러 자동 드로우·승패 판정 책임 분리 구현
- **수행 작업**
  - **참가자 다형성 인터페이스 및 구현체 분리(`Player.java`, `Dealer.java`, `Gamer.java`)**: 카드 수신·패 공개 공통 규약을 `Player` 인터페이스로 추상화하고 딜러 전용 `16 이하` 의무 드로우 규칙을 `Dealer` 내부에 캡슐화
  - **52장 무중복 카드 덱 및 승패 규칙 객체 구현(`Card.java`, `CardDeck.java`, `Rule.java`)**: 4무늬×13끗수 초기화·추출 즉시 제거 덱과 `21` 초과 버스트·편차(`21 - 합계`) 비교 승패 판정 로직 작성

## 핵심 기능
- **객체지향 8클래스 단일 책임 구조(`BlackJack` 패키지)**: 라운드 흐름 제어(`BlackJack`), 진입점(`Main`), 카드(`Card`), 덱(`CardDeck`), 참가자 추상화(`Player`·`Dealer`·`Gamer`), 심판(`Rule`) 분리
- **콘솔 대화형 히트 · 스탠드 라운드 루프**: 초기 2장 배분 후 사용자 추가 드로우 선택, 딜러 조건부 드로우, 버스트 즉시 판정 및 최종 승패 출력(단일 라운드 52장 덱 추출 및 J/Q/K `10`·Ace 기본 점수 도메인 범위)

```mermaid
flowchart LR
    Main["Main · BlackJack (라운드 제어)"] --> Deck["CardDeck (52장 무중복 추출)"]
    Main --> Player["Player 인터페이스 (Dealer · Gamer)"]
    Main --> Rule["Rule (21 버스트 · 승패 편차 판정)"]
```

## 문제 해결 과정 및 성과
- **덱 내 동일 카드 중복 지급 방지 및 라운드 제어-판정 결합도 해소**
  - **문제 및 원인**: 52장 리스트에서 난수 인덱스 조회만 수행하면 이미 지급된 카드가 재추출되는 상태 오류가 발생하고, `Main` 루프 안에 딜러 드로우 기준과 버스트 판정 조건문이 섞이면 클래스 결합도가 급증
  - **해결 과정**: `CardDeck` 추출 시 리스트 원소를 즉시 제거해 무중복 불변식을 보장하고, `16 이하` 드로우 책임은 `Dealer`로, `21 초과` 버스트·승패 비교 책임은 `Rule`로 각각 이관
  - **검증 및 성과**: JDK 21 표준 환경 무의존 컴파일·실행 검증 완료 및 이후 학부 프로젝트 전반의 도메인 객체 책임 분리 설계 기반 확립

## 빠른 실행
```bash
mkdir -p out
javac -d out src/*.java
java -cp out BlackJack.Main
```

## 디렉터리 구조
```text
├── src/
│   ├── Main.java · BlackJack.java  # 콘솔 진입점(BlackJack.Main) 및 라운드 진행 제어
│   ├── Card.java · CardDeck.java   # 52장 카드 도메인 객체 및 무중복 추출 덱
│   ├── Player.java                 # 참가자 공통 다형성 인터페이스
│   ├── Dealer.java · Gamer.java    # 딜러(16 이하 드로우) 및 사용자 패 구현
│   └── Rule.java                   # 21 초과 버스트 및 승패 편차 판정 규칙
└── docs/images/                    # 실제 JDK 21 콘솔 라운드 실행 출력 캡처
```
