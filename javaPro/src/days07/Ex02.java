package days07;

import java.util.Scanner;

// switch 로 수~가 책정
public class Ex02 {

	public static void main(String[] args) {

		/*
		int score;
		Scanner scanner = new Scanner(System.in);

		do {
			System.out.print("> 점수를 입력하세요(0~100): ");
			score = scanner.nextInt();
		} while (!(100 >= score && score >= 0)); // 유효성 검사

		switch (score/10) {
		case 10:
		case 9:
			System.out.print("수");
			break;
		case 8:
			System.out.print("우");
			break;
		case 7:
			System.out.print("미");
			break;
		case 6:
			System.out.print("양");
			break;
			default:
				System.out.print("가");
		}
		 */

		int score;
		Scanner scanner = new Scanner(System.in);

		do {
			System.out.print("> 점수를 입력하세요(0~100): ");
			score = scanner.nextInt();
		} while (!(100 >= score && score >= 0)); // 유효성 검사

		switch (score/10) {
		case 10, 9 -> System.out.print("수");
		case 8 -> System.out.print("우");
		case 7 -> System.out.print("미");
		case 6 -> System.out.print("양");
		default -> System.out.print("가");
		}

	} // main

} // class