# spring_bootcamp_day4

코드잇 부트캠프에서 클래스, 생성자, 메서드를 연습한 코드입니다.

## 학습 내용
- 클래스와 생성자: Person, Product, Rectangle, Circle, Student 클래스에 필드를 두고 생성자로 초기화합니다.
- 생성자 오버로딩: Student에 매개변수가 다른 생성자 4개를 정의합니다.
- static 필드: Student.count로 생성된 객체 수를 셉니다.
- 메서드: max, getAverage, isDivisible 등 값을 받아 결과를 반환하는 메서드를 작성합니다.
- 가변 인자: calculater.sum(int... numbers)로 개수가 정해지지 않은 정수의 합을 구합니다.

## 파일
| 파일 | 내용 |
|---|---|
| `src/Student.java` | 이름, 학번, 전공과 오버로딩된 생성자, introduce() |
| `src/Circle.java` | 필드와 max, getAverage, isDivisible 메서드 |
| `src/calculater.java` | 가변 인자 합계 메서드 |
| `src/Person.java` | 이름, 나이 필드와 생성자 |
| `src/Product.java` | 상품명, 가격, 재고 필드와 생성자 |
| `src/Rectangle.java` | 가로, 세로 필드와 생성자 |
| `src/Main.java` | 위 클래스들을 생성하고 메서드를 호출하는 실행 클래스 |

## 실행
IntelliJ에서 `src/Main.java`를 실행합니다.
