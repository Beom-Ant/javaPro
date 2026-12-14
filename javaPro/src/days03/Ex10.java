package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author beom
 * @date 2026. 11. 25. 오후 2:37:06
 * @subject [문제1]
 * @content 
 */
public class Ex10 {
	
	public static void main(String[] args) throws IOException {
		String name;
		int kor, eng, mat, tot;
		double avg;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("1. 이름 입력: ");
		name = br.readLine();
		System.out.print("2. 국어점수 입력: ");
		kor = Integer.parseInt(br.readLine());
		System.out.print("3. 영어점수 입력: ");
		eng = Integer.parseInt(br.readLine());
		System.out.print("4. 수학점수 입력: ");
		mat = Integer.parseInt(br.readLine());
		
		tot = (kor+eng+mat);
		avg = (double)tot/3;
		
		System.out.printf("이름: %s\n국어: %d\n영어: %d\n수학: %d\n총합: %d\n평균: %.2f", name, kor, eng, mat, tot,avg);
	}

}
