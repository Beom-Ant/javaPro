package days03;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * @author beom
 * @date 2026. 11. 25. 오후 12:13:45
 * @subject 키보드로부터 이름을 입력받아서 출력 (Print.in~) 
 * @content 표준입력장치
 */
public class Ex07 {

	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("> 이름을 입력하시오: ");
		
		//Unhandled exception type IOException
		String name = br.readLine();
		System.out.println(name);
		
	}

}
