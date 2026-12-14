package days02;


/** Alt + shift + J
 * @author beom
 * @date 2026. 11. 24. 오전 10:46:12
 * @subject System.out.println() 와 print() 메서드의 차이점 설명
 * @content 문자열 ""
 			문자 ''
 			3 + 5 에서의 + 는 덧셈 연산자이며,
 			" " + '' 에서의 + 는 문장 연결 연산자이다.
 			\n 개행 특수기호. 해당 특수기호 사용할 때에는 ' ' 
 			alt + shift + a = 블록 선택 모드 
 */
public class Ex01 {
	
	public static void main(String[] args) {
		// 자바에서는 문자열 앞 뒤에 "" 넣음.
		// 하나의 문자에서는 '' 넣음. 
		// → '오' 'A', "오영범" "Apple"
		// 실행문(statement) 뒤에는 명령 종결을 나타내는 ; 을 찍음. 웅 나두 알앙!! 아 그건 좀; ㅋ; 대화 종결
		System.out.println("오영범");// Ctrl + Alt + ↓ = 해당 줄 복사
		System.out.println(); //개행(== 줄바꿈)
		System.out.println('a'); 
		System.out.println("조래현");
		
		// Alt + shift + A = 블록 선택 모드
		System.out.println("------------------");
		System.out.print("AAA" + '\n'); // 여기서 +는 덧셈연산자가 아닌 '문자열 연결'연산자임. \n 개행
		System.out.print("BBB\n");
		System.out.print("CCC");
		System.out.println("-".repeat(20));
		// println 과 print 함수의 차이는 출력 후 개행(==줄바꿈) 여부이다.
		
		
	}

}
