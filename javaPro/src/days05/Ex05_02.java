package days05;

import java.io.IOException;

/**
 * @author beom
 * @date 2026. 11. 27. 오후 3:17:39
 * @subject 	ASCII 
 * @content 	10개씩 출력 후 개행 작업 [문제2]
 * 				10라인씩 출력
 */
public class Ex05_02 {

	public static void main(String[] args) throws IOException {
		int lineNumber = 1;
		
		for (int i = 0; i <= 255; i++) {
			if (i % 10 == 0) System.out.printf("%d: ", lineNumber);
			System.out.printf("[%c]",i);
			if (i % 10 == 9) {
				System.out.println();
				if(lineNumber % 10 ==0) {
					System.out.print("> 엔터를 치면 진행합니다.");
					System.in.read();
					System.in.skip(System.in.available());
				}
				lineNumber++;
			}
				
		} // for

	} // main

} // class
