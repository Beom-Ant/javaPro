package practice;

import java.io.IOException;

// 아스키코드

public class Practice22 {

	public static void main(String[] args) throws IOException {

		int l = 1;
		
		for (int i = 0; i <= 255; i++) {
			if (i % 10 == 0) {
				System.out.printf("[%d]: ", l);
			} // if1
			System.out.printf("(%c)", i);
			if (i % 10 == 9 ) {
				System.out.println();
				if (l % 10 ==0 ) {
					System.out.print("> 엔터를 눌러주세요: ");
					System.in.read();
					System.in.skip(System.in.available());
				} // if3
				l++;
			} // if2 
			
		} // for
		
	} // main

} // class
