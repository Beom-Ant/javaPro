package days08;

import com.util.Graphic2D;

/**
 * @author beom
 * @date 2026. 12. 2. 오전 9:04:10
 * @subject 
 * @content 
 */
public class Ex01 {

	public static void main(String[] args) {

		int [] lotto = new int[6];
		generateLottoNumbers(lotto);
		printLottoNumbers(lotto);

	} // main
	
	// 로또 번호 생성하는 코드 
	public static void generateLottoNumbers(int[] lotto) {
		int index = 0; // 생성되는 번호를 넣은 칸
		int n; 		   // 새로 뽑을 번호

		while (index <= 5) { // 5번 칸 이하일동안 반복
			do {
				n = (int)(Math.random()*45)+1; // 랜덤 뽑기 숫자 생성 코드
				/*
				same = false;
				n = (int)(Math.random()*45)+1;
				
				for (int i = 0; i < index; i++) {
					if (lotto[i] == n) {
						same = true;
						break;
					}
				}
				*/
			} while (isDuplicateLottoNumber(lotto, n, index)); // do-while
			System.out.println(n); // 새로 뽑은 값 출력해서
			lotto[index++] = n; // 배열[lotto] 현재 칸에 대입하고 한 칸 증가

		} //while 

	} // generateLottoNumbers
	
	public static boolean isDuplicateLottoNumber(int[] lotto, int n, int index) {
		for (int i = 0; i < index; i++) {
			if (lotto[i] == n) {
				return true;
			}
		}
		
		return false;
	} // isDuplicateLottoNumber
	
	private static void printLottoNumbers(int[] lotto) {
		Graphic2D.drawLine(22);
		System.out.printf("A 자 동 ");
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%02d ", lotto[i]);

		} // for
		System.out.println();
		Graphic2D.drawLine(22);
	} // printLottoNumbers
} // class