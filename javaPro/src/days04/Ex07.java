package days04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author beom
 * @date 2026. 11. 26. 오후 3:02:42
 * @subject [문제2] 정수를 입력받아서 홀수/짤수 출력하는 코딩
 * @content 	   (Switch문 사용해서)
 */

public class Ex07 {

	public static void main(String[] args) throws NumberFormatException, IOException {

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
				int n;
		System.out.print("> 정수(n)를 입력하세요: ");
		n = Integer.parseInt(br.readLine());
		
		switch (n%2) {
		case 0: // case 에는 무조건 값이 와야됨. 변수 사용 X
			System.out.println("Even Number");
			break;
		case 1:
			System.out.println("Odd Number");
			break;
		case -1:
			System.out.println("Odd Number");
			break;
		}
		
	} // main

} // class
