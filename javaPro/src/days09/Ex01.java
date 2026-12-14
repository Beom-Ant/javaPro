package days09;

/**
 * @author beom
 * @date 2026. 12. 3. 오전 9:34:52
 * @subject 재귀 함수
 * @content   ㄴ 함수 안에서 자기 자신을 다시 호출하는 함수
 */

public class Ex01 {
	
	public static void main(String[] args) {
		
		recall();	
		
		
	} // main 

	public static void recall() {
		System.out.println(" 특정 기능 수행하는 함수 ");
		System.out.println(" 특정 기능 수행하는 함수 ");
		
		recall();
	}
	
} // class
