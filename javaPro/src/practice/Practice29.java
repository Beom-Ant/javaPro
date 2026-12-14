package practice;

import java.util.Arrays;

public class Practice29 {

	public static void main(String[] args) {
		
		int [] lotto = new int [6]; // 로또 숫자 6개를 담을 칸 수
		int index = 0; // 지정하는 칸
		int n; // 새로 뽑을 숫자
		boolean same = false; // 중복값 확인용
		
		while (index <= 5) {
			do {
				same = false;
				n = (int)(Math.random()*45)+1;
				System.out.println(n);
				
				for (int i = 0; i < index; i++) {
					if (lotto[i] == n) {
						same = true;
						break;
					} // if
				} // for 
			} while (same);
			lotto[index] = n;
			index++;
			System.out.println(Arrays.toString(lotto));
		} // while
		

	} // main

} // class
