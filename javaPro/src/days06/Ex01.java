package days06;

import java.util.Iterator;

public class Ex01 {

	public static void main(String[] args) {

		for (int l = 1; l <= 9; l++) {
			System.out.printf("[%d단] \t", l);
		}
		System.out.println();

		for (int d = 2; d <= 9; d++) { // 단 수
			for (int i = 1; i <= 9; i++) {
				System.out.printf("%d*%d=%02d\t", i, d, d*i);
			} 
			System.out.println();

		}
	}

}
