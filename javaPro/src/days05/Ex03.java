package days05;

/**
 * @author beom
 * @date 2026. 11. 27. 오전 11:19:00
 * @subject break문 : 중단하고 제어문을 빠져나가라.
 * @content continue문 : 
 */
public class Ex03 {

	public static void main(String[] args) {
		
		int sum = 0;
		/*
		for (int i = 1; i <= 10; i++) {
			
			System.out.printf("%d+", i);
			sum += i;
		} 
		
		System.out.printf("=%d\n",sum);
		*/
		
		for (int i = 1; i <= 10; i++) {
			if (i%2==0) continue;
				System.out.printf("%d+", i);
				sum += i;
			
		}
		System.out.printf("=%d\nend",sum);
	
	} // main
	
} // class
