package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author beom
 * @date 2026. 11. 25. 오후 2:20:01
 * @subject 
 * @content 
 */
public class Ex09 {

	public static void main(String[] args) throws IOException {
		//국어 점수를 저장할 변수 선언
		int kor;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("> 국어 점수를 입력하세요: ");
		
		// Type mismatch: cannot convert from String to int
		// String num = br.readLine(); // readLine으로 끌고 온 값은 모두 String 으로 출력됨
		// kor = Integer.parseInt(num);
		
		kor = Integer.parseInt(br.readLine()); // 이 방법 좋음
		System.out.println(kor);
	}
}
