package days05;

public class Ex03_02 {

	public static void main(String[] args) {

		int i = 1;
		int sum = 0;

		/*
		while (i <= 10) {
			if (i>=6) break;
			System.out.printf("%d+", i);
			sum += i;
			i++;
		}

		System.out.printf("=%d", sum);
		 */

		while (i <= 10) {
			if(i%2==0) {
				i++;
				continue;
			}
			System.out.printf("%d+", i);
			sum += i;
			i++;
		}

		System.out.printf("=%d", sum);


	} // main

} // class
