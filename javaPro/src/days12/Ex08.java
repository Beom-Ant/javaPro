package days12;

/**
 * @author beom
 * @date 2026. 12. 8. 오후 3:23:49
 * @subject 
 * @content this 키워드
 * 			1. 정의: 현재 객체의 자기 자신의 주소값을 가리키는 [참조변수] ▶ 참조변수: 객체가 있는 메모리 주소를 저장하는 변수
 * 			   예)
 * 				m: 변수, 참조변수, 지역변수, 변수명
 * 				int [] m = new int[3];
 * 				p1: 변수, 참조변수, 지역변수, 객체
 * 				Point p1 = new Point(1, 2);
 * 			2. 용도 3가지
 * 				1) 멤버(필드, 메서드)를 가리킬 때의 this
 * 				2) 다른 생성자를 호출할 때의 this 
 * 				3) 단독(홀로)으로 사용될 때의 this
 * 					- 경우1: 매개변수로 this가 사용되는 경우 
 * 					- 경우2: 리턴값으로 this가 사용되는 경우
 */
public class Ex08 {
	
	public static void main(String[] args) {
		
		Point p1 = new Point();
		p1.dispPoint();  // > x = 10, y = 20
		
		Point p2 = new Point(5, 7);
		p2.dispPoint();  // > x = 5, y = 7
		
		Point xx = p1.plus(p2);
		xx.dispPoint();
		p1.dispPoint();
		
		// 메서드 체이닝
		p1
			.plus(p2)
			.dispPoint();
				
		
		
	} // main

} // class
