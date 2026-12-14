package days03;

/**
 * @author beom
 * @date 2026. 11. 25. 오후 5:08:46
 * @subject 조건연산자 == 삼항연산자
 * @content 항1 ? 항2 : 항3
 * 			항1 = 언제나 참 or 거짓
 * 			결과가 참이면 항2가 결과값, 거짓이면 항3이 결과값
 */

public class Ex12_06 {

	public static void main(String[] args) {
		
		int x = 10;
		int y = x < 5 ? 100 : 200 ;
		System.out.println("y의 값: " + y);
		
		int a = 50;
		int b = a < 20 ? 10 : 70;
		
		System.out.println("b의 값: " + b);
		
	}

}
