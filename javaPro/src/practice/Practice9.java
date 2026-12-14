package practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Practice9 {

	public static void main(String[] args) throws IOException {
		// [출력형식] 이름:  // 국어:  // 영어:  // 수학:  // 총점:  // 평균:  
		// 키보드로부터 입력받아서 출력할 것.
		
		String name;
		int kor, eng, mat, tot;
		double avg;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("> 이름을 입력하시오: ");
		name = br.readLine();
		
		System.out.print("국어성적: ");
		kor = Integer.parseInt(br.readLine());
		System.out.print("영어성적: ");
		eng = Integer.parseInt(br.readLine());
	 	System.out.print("수학성적: ");
		mat = Integer.parseInt(br.readLine());
		
		tot = kor + eng + mat;
		avg = (double) tot / 3;
		
		System.out.printf("이름: %s\n국어: %d\n영어: %d\n수학: %d\n총점: %d\n평균: %.2f",name,kor,eng,mat,tot,avg);
		
		
		 
		 
		
		
	}
}
