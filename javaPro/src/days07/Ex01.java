package days07;

import java.util.Scanner;

/**
 * @author beom
 * @date 2026. 12. 1. 오전 9:33:59
 * @subject 제어문 활용
 * @content 점수를 입력받아서 수우미양가 책정 
 */

public class Ex01 {

	public static void main(String[] args) {

		int score;
		Scanner scanner = new Scanner(System.in);

		do {
			System.out.print("> 점수를 입력하세요(0~100): ");
			score = scanner.nextInt();
		} while (!(100 >= score && score >= 0)); // 유효성 검사

		if ( score >= 90 ) {
			System.out.println("수");
		}   else if ( score >= 80 ) {
			System.out.println("우");
		}   else if ( score >= 70 ) {
			System.out.println("미");
		}   else if ( score >= 60 ) {
			System.out.println("양");
		} 	else {
			System.out.println("가");
		}









	} // main

} // class
