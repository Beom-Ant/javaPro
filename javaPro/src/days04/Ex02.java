package days04;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex02 {

	public static void main(String[] args) throws NumberFormatException, IOException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		/* [1] 숫자 비교
		int a = 100;
		int b;
		
		System.out.print("b를 입력하세요: ");
		b = Integer.parseInt(br.readLine());
		
		System.out.println(a==b ? "같다" : "다르다");
		*/
		
		/* [2] 문자열 비교
		String a = "오영범";
		String b;
		
		System.out.print("b를 입력하세요: ");
		b = br.readLine();
		
		System.out.println(a==b ? "같다" : "다르다"); -> 문자열 비교 시 == 는 사용 불가
		System.out.println(a.equals(b) ? "같다" : "다르다");	
		*/
		
		/*
		char a = 'A';
		char b;
		
		System.out.print("b를 입력하세요: ");
		b = br.readLine();
		
		System.out.println(a==b ? "같다" : "다르다"); 
		*/
		
		
		
	}
}
