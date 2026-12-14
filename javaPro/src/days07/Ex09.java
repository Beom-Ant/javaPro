package days07;

import java.util.Arrays;

import com.util.Graphic2D;

public class Ex09 {

	public static void main(String[] args) {

		int [] lotto = new int[6];
		generateLottoNumbers(lotto);
		printLottoNumbers(lotto);
	} // main

	private static void generateLottoNumbers(int[] lotto) {

		boolean isDuplicate= false;    
		int index = 0;
		int n;

		while (index <= 5) {
			do {
				isDuplicate = false;
				n = (int)(Math.random()*45)+1; 

				for (int i = 0; i < index; i++) {
					if( lotto[i] == n ) {
						isDuplicate = true;
						break;
					}
				}
			} while (isDuplicate);         
			lotto[index++] = n;

		} // while


	}

	/*
	// 중복이 된다면 true 리턴
	// 중복이 되지 않는다면 false 리턴
	public static boolean isDuplicateLottoNumber(int lotto [], int n, int index) {
		return false;
	}
	 */




	private static void printLottoNumbers(int[] lotto) {
		Graphic2D.drawLine(22);
		System.out.printf("A 자 동 ");
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%02d ", lotto[i]);

		} // for
		System.out.println();
		Graphic2D.drawLine(22);
	} // main

} // class

// 배열 중복값 확인 메서드
// 6개 로또 번호 집어넣는 메서드 v
// 6개 배열 출력 메서드 v