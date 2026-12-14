package days05;

public class Ex02_02 {

	public static void main(String[] args) {
	// 1~10까지 합 출력하는 for 문
		
		int i = 1;
		int sum = 0;
		/*
		while (i <= 10) {
			if( i%2 != 0 ) {
			System.out.printf("%d+", i );
			sum += i;
			} i++;
		}
		*/
		
		
		while (i <= 10) {
			if( i%2 != 0 ) {
			System.out.printf("%d+", i );
			sum += i;
			} i+=2;
		}
				
		System.out.printf("=%d", sum);
			
	} // main
	
} // class
