package practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Practice6 {

	public static void main(String[] args) throws IOException {
		
		// 홍길동이라는 학생의 이름을 선언하고, 그 학생의 국어 영어 수학 성적과 그 총합, 그리고 평균치 구하기
		
		String name = "홍길동";
		int kor, eng, mat, tot;
		double avg;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("> 학생의 이름:");
		name = br.readLine();
		
		System.out.print("1. 국어 성적: ");
		kor = Integer.parseInt(br.readLine());
		
		System.out.print("2. 영어 성적: ");
		eng = Integer.parseInt(br.readLine());
		
		System.out.print("3. 수학 성적: ");
		mat = Integer.parseInt(br.readLine());
		
		tot = kor + eng + mat;
		avg = (double)tot / 3;
		
		System.out.printf("이름: %s\n국어점수: %d\n영어점수: %d\n수학점수: %d\n총 합: %d\n평균: %.2f", name, kor, eng, mat, tot, avg);
	}
}
