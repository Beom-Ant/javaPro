package practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Practice8 {

	public static void main(String[] args) throws IOException {
		
		// 이름 오영범, 국어 영어 수학 총합 점수 표시하고 평균까지 내자.
		
		String name;
		int kor, eng, mat, tot;
		double avg;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("당신의 이름: ");
		name = br.readLine();
		System.out.print("1. 국어성적 : ");
		kor = Integer.parseInt(br.readLine());
		System.out.print("2. 영어성적: ");
		eng = Integer.parseInt(br.readLine());
		System.out.print("3. 수학성적: ");
		mat = Integer.parseInt(br.readLine());
		
		tot = kor + eng + mat ;
		avg = (double) tot / 3;
		
		System.out.printf("name: %s\n국어: %d점\n영어: %d점\n수학: %d점\n총 점: %d점\n평균: %.2f",name, kor, eng, mat, tot, avg);
		
		
	}
}
