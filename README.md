# Java Swing GUI & 이벤트 처리 실습

> 2026-2 문제해결및실습:Java (2분반) · 컴퓨터공학과 한휘제

Java Swing의 컴포넌트, 배치관리자, 이벤트 리스너를 활용한 GUI 프로그램과
컬렉션·제네릭·스레드 실습 문제를 정리한 저장소입니다.
대표 프로젝트는 입력한 금액을 화폐 단위별 개수로 환산하는 **GUI 동전 교환기**입니다.

## 프로젝트 구성

```
java-swing-practice/
├── assignments/                       # 과제 (Swing GUI)
│   ├── 11_MoneyChanger/               # ⭐ 대표 프로젝트: 동전 교환기
│   ├── 09_Plate4x4/                   # 4x4 컬러 바둑판
│   ├── 10_BlockMovingByKey/           # 방향키로 블록 이동
│   └── 10_BlockCreationAndDragging/   # 블록 생성 및 드래그 배치
├── practice/                          # 실습 문제 (콘솔, 온라인 저지 제출용)
│   ├── ch07_1_IntegerVector/
│   ├── ch07_2_StockHashMap/
│   ├── ch07_3_StringArrayList/
│   └── ch13_1_CountingThread/
└── docs/                              # 과제별 보고서 (실행 화면, 코드 설명)
```

## ⭐ 대표 프로젝트: 동전 교환기 (11장)

금액을 입력하고 "계산" 버튼을 누르면 오만원권부터 1원까지 가장 큰 단위부터 채워서
화폐별 개수를 보여줍니다.

**기본 기능**
- `setLayout(null)`로 절대 위치 배치 (JLabel, JTextField, JButton)
- 화폐 단위 배열과 나눗셈(`/`)·나머지(`%`) 연산을 이용한 환산 알고리즘

**추가 기능**
1. **Enter 키로 계산**: 금액 입력 후 Enter를 누르면 계산 버튼을 누른 것처럼 동작 (`ActionListener`, `doClick()`)
2. **입력 검증**: 숫자가 아닌 값, 음수, int 범위 초과를 구분해 경고 창 표시 (`NumberFormatException`, 정규식, `JOptionPane`)
3. **화폐 선택**: 화폐별 체크박스로 사용할 단위를 고르고, 나누지 못한 잔액을 표시 (`JCheckBox`, `ItemListener`)

## 과제

| 과제 | 내용 | 추가 기능 | 핵심 기술 |
|---|---|---|---|
| [4x4 컬러 바둑판](assignments/09_Plate4x4) | GridLayout으로 16색 바둑판 구성 | 방향키로 칸 이동, 이동한 칸 색을 랜덤 변경, 선택 칸 테두리 표시 | `GridLayout`, `KeyAdapter` |
| [방향키 블록 이동](assignments/10_BlockMovingByKey) | 5x5 격자에서 상하좌우 키로 파란 블록 이동 | 지나간 자국 표시, Space로 자국 지우기, 마우스 클릭으로 순간이동 | `KeyListener`, `MouseAdapter`, 포커스 처리 |
| [블록 생성 및 드래그](assignments/10_BlockCreationAndDragging) | m 키로 랜덤 색 블록 생성, 드래그로 이동 | 더블클릭으로 블록 삭제, c 키로 전체 삭제 | `MouseListener`, `MouseMotionListener` |
| [동전 교환기](assignments/11_MoneyChanger) | 금액을 화폐 단위별 개수로 환산 | 위 "추가 기능" 참고 | `JTextField`, `JCheckBox`, `ActionListener` |

## 실습 문제

| 문제 | 내용 | 사용 기술 |
|---|---|---|
| [7장-1 IntegerVector](practice/ch07_1_IntegerVector) | -1이 입력될 때까지 정수를 받아 최솟값 출력 | `Vector<Integer>` |
| [7장-2 StockHashMap](practice/ch07_2_StockHashMap) | 주식 종목과 가격을 저장하고 검색 | `HashMap<String, Integer>` |
| [7장-3 StringArrayList](practice/ch07_3_StringArrayList) | 한 줄을 입력받아 중복 단어 제거 후 출력 | `ArrayList<String>`, `split()` |
| [13장-1 CountingThread](practice/ch13_1_CountingThread) | 1부터 N까지 출력하는 스레드 | `Thread` 상속, `start()` |

## 실행 방법

JDK 8 이상이 필요합니다.

```bash
# 과제 (GUI 창이 열림)
cd assignments/11_MoneyChanger
javac -encoding UTF-8 MoneyChangerFrame.java
java MoneyChangerFrame

# 실습 문제 (콘솔 입력)
cd practice/ch07_1_IntegerVector
javac -encoding UTF-8 Main.java
echo "100 200 66 33 77 -1" | java Main
# 출력: The least integer is 33.
```

## 배운 점

- 순서대로 실행되는 콘솔 프로그램과 달리, 키보드·마우스·버튼 이벤트에 반응하는 **이벤트 기반 구조**를 이해했습니다.
- 방향키가 동작하지 않는 문제를 디버깅하며 **포커스**(`setFocusable`, `requestFocus`)의 역할을 알게 되었습니다.
- 잘못된 입력을 유형별로 나눠 처리하면서 **사용자 입장에서 테스트하고 개선**하는 습관을 길렀습니다.
- 컬렉션, 제네릭, 스레드를 실습 문제로 익히며 백엔드 개발의 기초를 다졌습니다.
