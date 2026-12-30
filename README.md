# Java SE 실습

변수와 제어문부터 객체지향, 예외 처리, 컬렉션까지 10단계로 익히는 Java 예제입니다. 마지막 단계에서는 회원을 등록하고 동명이인을 검색한 뒤 연령대별 통계를 계산합니다.

## 회원 관리 예제 실행하기

JDK 21에서 실행을 확인했습니다. 저장소 최상위 폴더에서 아래 명령을 실행하면 필요한 클래스가 `bin/`에 생성됩니다.

```sh
javac -encoding UTF-8 -d bin -sourcepath src src/basic/step10_layer/control/MemberDemo.java
java -cp bin basic.step10_layer.control.MemberDemo
```

[MemberDemo.java](src/basic/step10_layer/control/MemberDemo.java)는 회원 네 명을 등록합니다. 이름이 같은 두 명을 구분하기 위해 등록할 때 각 회원에게 고유 ID를 부여합니다.

| 확인할 동작 | 실행 결과 |
| --- | --- |
| 이름으로 검색 | 김하늘 두 명을 서로 다른 ID로 조회 |
| 존재하지 않는 ID로 조회 | `M9999`를 찾지 못하면 예외 메시지를 출력하고 다음 단계로 진행 |
| 연령대별 통계 | 성인 3명, 미성년 1명, 평균 나이 29.3세 |
| 회원 삭제 | 등록된 회원을 삭제하면 `true`, 없는 ID를 삭제하면 `false` 반환 |

[Member](src/basic/step10_layer/entity/Member.java)는 회원 한 명의 정보를 담고, [MemberManager](src/basic/step10_layer/control/MemberManager.java)는 등록·조회·삭제와 통계를 담당합니다. ID 조회에 실패하면 [MemberNotFoundException](src/basic/step10_layer/exception/MemberNotFoundException.java)이 발생합니다.

## 단계별 예제

| 단계 | 주제 | 코드에서 확인할 내용 |
| :---: | --- | --- |
| 01 | [기본 문법](src/basic/step01_syntax) | 변수, 연산자, 문자열, 조건문과 반복문 |
| 02 | [배열](src/basic/step02_array) | 배열을 만들고 인덱스로 요소에 접근하기 |
| 03 | [메서드](src/basic/step03_method) | 인자로 값을 전달하고 결과를 반환받기 |
| 04 | [클래스](src/basic/step04_class) | 상품 정보를 `Product` 객체로 다루기 |
| 05 | [정적 멤버](src/basic/step05_static) | 여러 객체가 공유하는 카운터의 값 확인하기 |
| 06 | [상속](src/basic/step06_inheritance) | `Employee`와 `Manager`의 공통 기능과 차이 비교하기 |
| 07 | [다형성](src/basic/step07_polymorphism) | 원과 사각형을 같은 `Shape` 배열에 담아 넓이 계산하기 |
| 08 | [예외 처리](src/basic/step08_exception) | 잘못된 나이를 입력했을 때 사용자 정의 예외 처리하기 |
| 09 | [컬렉션](src/basic/step09_collection) | `List`의 순서와 `Map`의 키를 이용한 조회 비교하기 |
| 10 | [회원 관리](src/basic/step10_layer) | 회원 데이터, 관리 기능, 예외를 패키지별로 분리하기 |

## 응용 실습

아래 두 예제는 잘못된 입력을 넣어 예외 처리 동작을 확인합니다. 실행 시 출력되는 오류 메시지가 예상 결과입니다.

- [학생 관리](src/mylab/student/control/StudentTest.java) · 학년을 5로 변경하면 `InvalidGradeException`이 발생합니다. 유효한 학년은 1~4입니다.
- [계좌 관리](src/workshop/account/control/AccountTest.java) · 10만 원을 입금하고 21만 원을 출금하면 `InsufficientBalanceException`이 발생합니다.

```sh
javac -encoding UTF-8 -d bin -sourcepath src src/mylab/student/control/StudentTest.java src/workshop/account/control/AccountTest.java
java -cp bin mylab.student.control.StudentTest
java -cp bin workshop.account.control.AccountTest
```

[← LG CNS 학습 기록](https://github.com/chldnjswo/LG_CNS)
