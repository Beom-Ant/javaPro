package days11;

import days10.Car;

public class Ex01 {
	
	public static void main(String[] args) {
		
		// 변수 선언 형식
		// 자료형 변수명 ;
		Car myCar = new Car(); // new 연산자 통해 생기는 메모리 = 인스턴스
		
		myCar.name = "K9";
		System.out.println( myCar.name );
		
		myCar.dispCarInfo();
	}
}

/* 
 * 객체: 물질적으로 혹은 추상적으로 존재하는 것 중 식별 가능한 것
 * 클래스: 객체를 만들기 위한 설계도
 * 인스턴스: 클래스로부터 생성된 객체...?...
 * 
 * OOP: Object-Oriented Programming
 *  - 여러 개체를 만든 뒤, 각 개체를 조합하여 하나의 완성된 프로그램으로 만듦
 *  	- 다형성: 하나의 실행으로 여러 개의 결과로 이어짐
 *  	- 캡슐화: 
 *  
 *  클래스의 구성요소
 * 		- 필드, 메서드, 생성자
 * 
 * 	클래스의 선언형식
 * 		- 접근제어자 기타지정자 클래스명 클래스이름 [extends 부모클래스] [implement 인터페이스]
 */
