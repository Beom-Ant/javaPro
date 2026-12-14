package practice;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Practice11 {

	public static void main(String[] args) throws NumberFormatException, IOException {
		
		int a;
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.print("> 숫자를 입력하시오: ");
		a = Integer.parseInt(br.readLine());
		
		if (a < 10) {
			System.out.print("당신은... 보기보다 어리석군요");
 		}  else if (a > 20) {
 			System.out.print("당신은... 정말 장난 아니게 무섭군요");
 		} else {
 			System.out.println("나가죽엇!");
 		}
		
	}
}

