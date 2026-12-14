package days07;

import java.util.Scanner;

public class Ex08 {

	public static void main(String[] args) {
		// 입력 받은 연도 평년 or 윤년 출력 

		/*
		 * 태양력
		 * 1년 : 365.2422일
		 */

		int year = getYear();
		boolean result = isLeapYear(year);
		
		if (result) {
			System.out.print("윤년(leap year)");
		} else {
			System.out.print("평년(common year)");
		}


	} // main

	private static boolean isLeapYear(int year) {
		if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
			return true;
		} else {
			return false;
		}
	}


	private static int getYear() {
		int year;
		Scanner scanner = new Scanner(System.in);
		do {
			System.out.print("> 연도를 입력: ");
			year = scanner.nextInt();
		} while (!(year>=1)); 
		return year;
	}

} // class
