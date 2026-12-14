package days08;

public class Ex04 {

	public static void main(String[] args) {
		int sum = 0;
		
		// 출력문: 1-2+3-4+5-6+7-8+9-10+=-5
		
		for (int i = 1; i <= 10; i++) {
			if (i%2 != 0) {
				System.out.printf("%d-", i);
				sum += i;
			} else {
				System.out.printf("%d+", i);
				sum -= i;
			}
		}
		System.out.printf("=%d\n", sum);
	} // main

} // class
