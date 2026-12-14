package days05;

import java.util.Scanner;

public class Ex01_02 {

	public static void main(String[] args) {

		int a;
		int sum = 0;

		Scanner scanner = new Scanner(System.in);
		System.out.print("> 정수를 입력하시오: ");
		a = scanner.nextInt();

//		switch (a%2) {
//		case 0:
//			System.out.printf("%d은/는 Even Number입니다.\nend",a);
//			break;
//		default:
//			System.out.printf("%d은/는 Odd Number입니다.\nend",a);
//			break;
//		}
		//JDK 14 이상
		switch (a % 2) {
		  case 0 -> System.out.printf("%d은/는 Even Number입니다.%nend", a);
		  default -> System.out.printf("%d은/는 Odd Number입니다.%nend", a);
			}		
	}

}
