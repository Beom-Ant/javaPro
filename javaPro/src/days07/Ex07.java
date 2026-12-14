package days07;

import java.util.Scanner;

public class Ex07 {

	public static void main(String[] args) {
		
		int n;
		Scanner scanner = new Scanner(System.in);

		do {
			System.out.print("> 정수(n) 입력: ");
			n = scanner.nextInt();
		} while (!(n>=1)); 
		
		
		int sum = 0;
		for (int i = 1; i <= n; i++) {
			sum += i;
		}
		
		System.out.printf("1~%d의 합은 [%d] 입니다.\n", n, sum);

	} // main

} // class
