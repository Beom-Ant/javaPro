package practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*
 * [1] if문 활용해서 출력받은 값 짝/홀 여부 확인
 * [2] switch문 활용해서 출력받은 값 짝/홀 여부 확인
 * [3] for문 활용해서 1~10의 합을 도출하고, 출력형식은 1+2+3+...+10=55
 * [4] while문 활용해서 1~10의 합을 도출하고, 출력형식은 1+2+3+...+10=55
 */

public class Practice17 {
	
	public static void main(String[] args) throws NumberFormatException, IOException  {
		
		/* [1]
		
		int a;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.print("> 정수를 입력하시오: ");
		a = Integer.parseInt(br.readLine());
		
		if(a%2==0) {
			System.out.printf("%d은/는 Even Number입니다.\nend", a);
		} else {
			System.out.printf("%d은/는 Odd Number입니다.\nend", a);
		} 
		
		*/
		
		
		/* [2]
		
		int a;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.print("> 정수를 입력하시오: ");
		a = Integer.parseInt(br.readLine());
		
		switch (a%2) {
		case 0:
			System.out.printf("%d은/는 Even Number입니다.\nend", a);
			break;
		default:
			System.out.printf("%d은/는 Odd Number입니다.\nend", a);
			break;
		}
		
		*/
		
		
		/* [3]
		
		int sum = 0;
		
		for (int i = 1; i <= 10; i++) {
			sum += i;
			if(i < 10) {
				System.out.printf("%d+", i);
			} else {
				System.out.printf("%d=%d\nend",i, sum);
			}
		}
		
		*/
		
		
		/* [4]
		
		int i = 1;
		int sum = 0; 
		
		while (i <= 10) {
			sum += i;
			if(i<10) {
				System.out.printf("%d+", i);
			} else {
				System.out.printf("%d=%d\nend", i, sum);
			}i++;
		}
		
		*/	

	} // main

} // class
