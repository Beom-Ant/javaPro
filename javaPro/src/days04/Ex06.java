package days04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author beom
 * @date 2026. 11. 26. 오후 2:24:51
 * @subject 
 * @content 
 */

public class Ex06 {

	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int n;
		System.out.print("> 정수(n)를 입력하세요: ");
		n = Integer.parseInt(br.readLine());
//		System.out.println(n);
		
		if ( n % 2 == 0 ) { 
			System.out.println("Even Number");
		} 
		
		if ( n % 2 != 0 ) {
			System.out.println("Odd Number");
		}
		
		System.out.println("End");
		
	} // main

} // class
