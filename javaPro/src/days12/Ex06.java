package days12;

/**
 * @author beom
 * @date 2026. 12. 8. 오후 2:09:40
 * @subject 
 * @content 
 * 		1. 기본형 매개변수와 참조형 매개변수
 * 			1) 기본형 매개변수: 매개변수로 정수를 받아서 x,y 좌표값을 이동시키는 메서드 
 * 			2) 참조형 매개변수: 
 * 		2. 기본형 리턴자료형과 참조형 리턴자료형
 * 
 * 		Point 클래스를 사용하여 설명 ~
 */
public class Ex06 {
	
	public static void main(String[] args) {
		
		// [2] 참조형 매개변수 설명 - 배열, 클래스, 인터페이스
		Point p1 = new Point(10, 20);
		Point p2 = new Point(3, 5);
		
		Point p3 = Point.plus(p1, p2);
		p3.dispPoint();
				
		
		/* [1] 기본형 매개변수 설명
		Point p1 = new Point(10, 20);
		p1.dispPoint();
		
		p1.offsetPoint(50);
		
		p1.dispPoint();
		*/
		
	} // main

} // class
