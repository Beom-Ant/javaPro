package days07;

/**
 * @author beom
 * @date 2026. 12. 1. 오전 11:40:03
 * @subject 메소드(method) 설명
 * @content == 함수(function)
 */

public class Ex05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		drawLine(25);
		System.out.println(" 부서명  : 사원명 ");
		drawLine(20,"-");
		System.out.println(" 영업부  : 조래현 ");
		System.out.println(" 총무부  : 임문교 ");
		System.out.println(" 생산부  : 오영범 ");
		drawLine(25);

	} // main
	
	public static void drawLine(int n, String style) {
		System.out.print("=");
		for (int i = 1; i <= n; i++) {
			System.out.print(style);
		}
			System.out.println("=");
	}

	// 메서드 선언 부분
	// Duplicate method drawLine() in type Ex05
	// 메서드 이름은 동일하고 매개변수 갯수나 타입이 다른 중복함수를 선언할 수 있다.
	// 리턴자료형(void)의 유무는 중요하지 않음
	// 중복함수 == Overloading(오버로딩) == 매개변수 갯수나 타입이 다른 중복함수
	public static void drawLine(int n) {
		System.out.print("=");
		for (int i = 1; i <= n; i++) {
			System.out.print("-");
		}
			System.out.println("=");
	}
	
	public static void drawLine() {
		System.out.println("=--------------=");
	}
} // class
