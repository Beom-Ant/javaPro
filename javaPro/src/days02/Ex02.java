package days02;

/**
 * @author beom
 * @date 2026. 11. 24. 오전 10:48:56
 * @subject 변수, 상수 설명
 * @content 1. 변수(Variable, var)
 			   - 변하는 수
 			   - [암기!!] 변수의 정의: 메모리 상의 값을 저장하는 저장공간을 변수라고 함.
 			   - 변수 선언 시 2가지 고려: 메모리 크기 할당량 지정 / 타입(종류) 
 			   - [암기!!] 변수 선언 형식 공식
 			   			: 데이터 타입(자료형) 변수명 ; 
 */
public class Ex02 {
	
	public static void main(String[] args) {
		
		System.out.println("-".repeat(30));
		// 본인 이름을 변수 선언해서 기억공간에 할당하고
		// ▶ 데이터 타입(자료형) 변수명 ;
		// 해당 변수를 출력할 것
		
		String name;
		name = "오영범"; // = 대입 연산자
		//우측항의 값을 변수(좌측 기억공간)에 할당하겠다.
		
		System.out.println("오영범");
		System.out.println(name);
		name = "홍길동";
		System.out.println(name);
		
		System.out.println("-".repeat(30));
		
		System.out.println(3 + 5);
		System.out.println("3" + "5"); // "35" 숫자 35가 아닌 문자열 35임.
		System.out.println('3' + '5'); // 
		System.out.println("3" + 5); // "문자열 3"과 숫자 5가 합쳐지면 연결 연산자가 된다.
	}

}


