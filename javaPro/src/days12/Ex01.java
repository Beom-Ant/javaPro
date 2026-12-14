package days12;

/**
 * @author beom
 * @date 2026. 12. 8. 오전 9:09:23
 * @subject 
 * @content 
 */
public class Ex01 {
	
	public static void main(String[] args) {
		/*
		 * [생성자] ★★★암기!
		 * 1. constructor
		 * 2. 일종의 메서드(동작을 처리하는 묶음)이다.
		 * 3. 리턴자료형 X (void도 붙이지 않음), 반드시 메서드이름 == 클래스 이름
		 * 4. 호출 시기: 생성자는 메서드임에도 인위적으로 호출할 수 없다. ★★
		 * 5. 호출 시기: 객체가 생성될 때 자동으로 호출된다. ★★
		 * 6. 역할: 필드(멤버변수) 초기화
		 * 7. 생성자는 오버로딩(중복함수) 가능하다.
		 * 8. 생성자는 상속되지 않는다.
		 * 9. 생성자가 하나도 선언되지 않았다면 컴파일러가 [default 생성자]를 추가한다.
		 */
		
		Point p1 = new Point();
		
		// The field Point.x is not visible ▶ (is not visible) == 접근지정자로 인해 숨겨져있다.
//		p1.x = 100;
		p1.setX(10);
		p1.setY(20);
		
		p1.dispPoint();
		
		
		
		
		System.out.println(" end. ");
		
	}

}
