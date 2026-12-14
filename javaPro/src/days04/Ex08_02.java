package days04;

/**
 * @author beom
 * @date 2026. 11. 26. 오후 3:21:35
 * @subject [문제3] 1~10까지의 합 구해서 출력(for 문 사용)
 * @content 
 */

public class Ex08_02 {

	public static void main(String[] args) {
	
		int sum = 0;
		
		for (int i = 1; i <= 10; i++) {
			
			System.out.printf("%d+", i);
			sum += i;
			
		}
		System.out.printf("=%d",sum);
	
	} // main
	
} // class

