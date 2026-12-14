package days05;

public class Ex02 {

	public static void main(String[] args) {
	// 1~10까지 합 출력하는 for 문
		
		int sum = 0;
		/*
		for (int i = 1; i <= 10; i++) {
			if(i%2 != 0) {
				System.out.printf("%d+",i);
				sum += i;
			}
		}
		System.out.printf("=%d\n", sum);
		*/
		
		for (int i = 1; i <= 10; i+=2) {
			System.out.printf("%d+",i);
			sum += i;
		}System.out.printf("=%d\n", sum);
		
			
	} // main
	
} // class
