package days03;

/**
 * @author beom
 * @date 2026. 11. 25. 오전 9:02:07
 * @subject 
 * @content 
 */
public class Ex01 {

	public static void main(String[] args) {
		
		// 음수 표현: 2의 보수법
		// 0 양수, 1 음수
		// [부호비트][0][0][0][1][0][1][0]
		byte b = -10;
		// 1) 절대치: 10 
		// 2) 2진수			0000 1010
		// 3) 보수			1111 0101
		// 4) 					   +1
		//					1111 0110
		
		System.out.println(b);

	}

}


		/*
		//1. 이름 저장 변수
		String name = "오영범";
		
		//2. 국어, 영어, 수학 점수 선언
		byte kor = 58, eng = 91, mat = 30;
		
		//3. 3과목 총점 및 평균 변수 선언 
		short tot = (short)(kor + eng + mat);
		double avg = (double)tot/3;
		
		//4. 출력
		System.out.printf("이름: [%s] 국어: %d점, 영어: %d점, 수학: %d점, 총점: %d점, 평균: %.2f점",name, kor, eng, mat, tot, avg);
		
		//5. 데이터타입(자료형)의 정의
		//   저장하려는 값의 형식과 크기를 정의하는 것
		
		//6. 변수: 메모리 값을 저장하는 기억 공간
		//   상수: 절대 변하지 않는 기억 공간(final로 확정함) 
	   */
