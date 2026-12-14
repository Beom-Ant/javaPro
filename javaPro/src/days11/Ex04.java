package days11;

/**
 * @author beom
 * @date 2026. 12. 7. 오전 11:39:20
 * @subject 
 * @content 
 */
public class Ex04 {

	public static void main(String[] args) {
		
		// Time 클래스와 Ex04는 모두 days11 패키지 안에 있는 클래스이기에 패키지 내부라고 할 수 있다.
		
		Time t = new Time();
		t.hour = 12;
		t.minute = 18;
		t.second = 10;
		
		System.out.println(t.hour);

		/*
		 *  1. 클래스 선언할 때 접근지정자 설명
		 *  	 ㄴ	1) public				: 패키지 내부/외부 어디서든지 사용(참조/상속)이 가능하다.
		 *  		2) (default == package)	: 패키지 내부에서만 사용(참조/상속)이 가능하다.
		 *  		3) protected			: 중첩 클래스를 선언할 때만 사용 가능하다.
		 *  		4) private				: 중첩 클래스를 선언할 때만 사용 가능하다.
		 *  2. 필드 혹은 메서드 선언할 때 접근지정자 설명
		 */

	} // main

} // class


