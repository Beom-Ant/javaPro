package days08;

public class Ex04_02 {

	public static void main(String[] args) {
		// 출력문: 1-2+3-4+5-6+7-8+9-10+=-5
		boolean sw = true;  // 한 번씩 번갈아가며 수행할 때에는 이처럼 불린형 sw 끼고 하자
		int sum = 0;
		for (int i = 1; i <= 10; i++) {
			if ( sw ) {
				System.out.printf("%d-", i);
//				sw = false;
				sum += i;
			} else {
				System.out.printf("%d+", i);
//				sw = true;
				sum -= i;
			}
		sw = !sw;
		}
		System.out.printf("=%d\n", sum);
	} // main

} // class
