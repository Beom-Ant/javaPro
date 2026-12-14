package days07;

import java.util.Scanner;

public class Ex07_02 {

	public static void main(String[] args) {
		
		
		int o = getNumberGreaterThanOne();
		int result = sumToO(o);
				
		System.out.printf("1~%d의 합은 [%d] 입니다.\n", o, result);

	} // main

	
	public static int sumToO(int o) {
		int sum = 0;
		for (int i = 1; i <= o; i++) {
			sum += i;
		}
		return sum;
	}
	
	public static int getNumberGreaterThanOne() {
		int o;
		Scanner scanner = new Scanner(System.in);

		do {
			System.out.print("> 정수(o) 입력: ");
			o = scanner.nextInt();
		} while (!(o>=1)); 
		return o;
	}
	
	
} // class
