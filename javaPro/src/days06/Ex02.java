package days06;

import java.util.Scanner;
// 국어 성적 입력받고
public class Ex02 {

	public static void main(String[] args) {

		int kor;
		Scanner scanner = new Scanner(System.in);
		
		int a = 3;
		
		do {
			if(a == 4) {
				System.out.print("> 점수를 잘못 입력하였습니다.\n > 0~100까지의 정수값을 입력하세요.\n");
			}
			a = 4;
			System.out.print("> 국어점수를 입력하세요(0~100): ");
			kor = scanner.nextInt();
		} while (0 > kor || kor > 100);
		
		System.out.printf("입력받은 국어 점수는 %d점입니다\n", kor);

		

	} // main

} // class
