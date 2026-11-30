# Singleton DP 실습

## 1. 실습 목적

Java를 이용하여 Singleton 패턴을 구현하고, 
여러 참조 변수가 동일한 인스턴스를 공유하는지 확인한다.

## 2. 실행 환경

- Language : Java
- Java Version : 26.0.2.1
- OS : Windows 11 Home 25H2

## 3. 파일 구성

- Singleton.java : Singleton 클래스 구현
- Main.java : 동일 인스턴스 및 상태 공유 확인

## 4. 실행 방법

### 컴파일

```bash
javac Singleton.java Main.java
```

### 실행

```bash
java Main
```

## 5. 실행 결과

```text
 $ java Main
Same instance: true
Before invrement:
a.count: 0
b.count: 0
After increment:
a.count: 1
b.count: 1
```

## 6. Singleton 구현 원리

인스턴스는 new Singleton()을 통해 생성되어 힙 메모리에 존재한다. 그리고 생선된 인스턴스의 참조가 Singleton 클래스의 static 필드인 instance에 저장되어 클래스 차원에서 관리된다. 반복 요청 시 조건문에 의해 인스턴스가 null인 최초 호출 시에만 new 키워드를 통해 새 객체를 생성하고, 이후에는 기존 인스턴스에 저장된 참조를 그대로 반환하기 때문에 반복 요청은 새 객체를 만들지 않는다. == 연산자의 결과가 true이며, 이는 단순히 값이 같은 것이 아니라 동일한 객체를 가리키는 것을 뜻한다. 또한 이에 의해 상태 변경이 공유되는 것 또한 count 값을 통해 확인 되었다.