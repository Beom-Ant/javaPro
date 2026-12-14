package days11;

import days10.Car;

/**
 * @author beom
 * @date 2026. 12. 7. 오전 10:01:58
 * @subject 
 * @content 
 */
public class Ex02_02 {

	public static void main(String[] args) {
		Car c1 = new Car();
		c1.name = "K5";
		System.out.println(c1.name);
		// 객체명.메서드명()
		Ex02_02 obj = new Ex02_02();
		obj.classCopy(c1);
		
		System.out.println(c1.name);
	} // main

	public void classCopy(Car car) {
		car.name = "kkk";
		System.out.println("> 클래스 복사 메서드 호출됨.");
	}

} // class
