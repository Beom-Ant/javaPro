package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Ex08 {

	public static void main(String[] args) throws IOException {
		
		String name = "오영범";
		
		// Alt + Shift + Y = 자동 개행
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("> 이름을 입력하세요: ");
		
		name = br.readLine();
		System.out.println(name);
		
	}
}
