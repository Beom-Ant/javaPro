package days03;

/**
 * @author beom
 * @date 2026. 11. 25. 오후 4:07:24
 * @subject 논리연산자(Logical Operator)
 * @content 
 */

public class Ex12_04 {

	public static void main(String[] args) {
		
		boolean flag = false;
		System.out.println(flag); // false
		
		flag = !flag;
		System.out.println(flag); // true
		
		
	/*
		// [&&] 일반 논리 AND 연산자 - 모두 참일 때 참인 연산자
		//      true && true -> true
		//      true && false -> false
		//      false && true -> false
		//      false && false -> false
		System.out.println( 3 > 5 && 10 < 100 ); // → false	
									dead code = 굳이 실행할 필요 없는 코드
	*/										
	
		
	/*
		// [||] 일반 논리 OR 연산자
		//      true || true -> true
		//      true || false -> true
		//      false || true -> true
		//      false || false -> false
	    System.out.println( 10 < 100 || 3 > 5 ); // → true	
	    							dead code = 굳이 실행할 필요 없는 코드
	*/
		
		
	/*
		// [!] 부정(NOT) 연산자
		//	   true 부정 → false = !true
		//     false 부정 → true = !false
		System.out.println( ! ( 3 > 5 ) ); // → !(false) → true
		System.out.println( !true ); // → false
	*/
		
	}
}
