package days05;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Ex01 {
	
	public static void main(String[] args) throws NumberFormatException, IOException {
		
		int a;
		
//		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		Scanner scanner = new Scanner(System.in);
		System.out.print("> 정수를 입력하시오: ");
		
//		a = Integer.parseInt(br.readLine());
		a= scanner.nextInt();
		
		
		if (a%2==0) {
			System.out.printf("%d은/는 Even Number입니다.\nend", a);
		} else {
			System.out.printf("%d은/는 Odd Number입니다.\nend", a);
		}
	}

}
