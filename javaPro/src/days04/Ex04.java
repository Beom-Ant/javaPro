package days04;

/**
 * @author beom
 * @date 2026. 11. 26. 오전 11:27:23
 * @subject 연산자를 사용해서 수식을 만드는 연습
 * @content 
 */

public class Ex04 {

	public static void main(String[] args) {
		
		int a = 10;
		// 짝수란, 2로 나누었을 때 나머지가 0인 정수
		// 수식: a % 2 == 0
		
		// 홀수란, 2로 나누었을 때 나머지가 1 혹은 -1인 정수
		// 수식: a % 2 == 1 || a % 2 == -1              a % 2 != 0 
		
		
		System.out.println( a % 2 != 0 ? "짝수입니다" : "홀수입니다" );
		
		// a가 3의 배수
		// 수식: a % 3 == 0
		
		// a는 2의 배수이지만 6의 배수는 아니다.(&&연산자) // 이거나~ 일 때는 ||or 연산자 사용
		// a % 2 == 0 && a % 6 != 0
		
	}
}
