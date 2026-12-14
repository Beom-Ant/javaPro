package days11;

import days10.Car;

/**
 * @author beom
 * @date 2026. 12. 7. 오전 10:01:58
 * @subject 
 * @content 
 */
public class Ex02 {
	
	public static void main(String[] args) {
		
		// 클래스의 복사(Copy)와 복제(Clone)
		Car c1 = new Car();
		c1.name = "K9";
		
//		Car c2 = new Car();
//		c2.name = "K5";
		
		// c1의 저장공간에 있는 인스턴스의 주소값을 c2에도 할당함. 
		// 객체는 2개고 인스턴스는 1개 -> 클래스(객체) 복사(Copy)
		Car c2 = c1; // new 연산자가 없으니 인스턴스는 새로 생성되지 않음.
		
		c1.name = "k3";
		System.out.println(c2.name);
		
	} // main

} // class



