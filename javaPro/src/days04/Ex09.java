package days04;

/**
 * @author beom
 * @date 2026. 11. 26. 오후 4:47:57
 * @subject [문제4] 1~10까지의 합 구해서 출력(while 문 사용)
 * @content 
 */
public class Ex09 {
	
		public static void main(String[] args) {

			// for 문
			int sum = 0;
			for (int i = 1; i <= 10; i++) {
				System.out.printf("%d+", i);
				sum += i;
				} System.out.printf("=%d___end\n", sum);
				
			//  while 문
			int a = 1;
			int tot = 0;
			while (a <= 10) {
				System.out.printf("%d+", a);
				tot += a;
				a++;
				} System.out.printf("=%d___end\n", tot);
			
	} // main
} // class
