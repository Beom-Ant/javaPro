package days09;

import java.util.Scanner;

import com.util.Graphic2D;

/**
 * @author kenik
 * @date 2026. 12. 3. 오후 4:24:13
 * @subject 로또 게임
 * @content  게임횟수를 입력받아서 게임횟수 만큼 로또 번호를 생성하고 출력하는 코딩.
 */
public class Ex05_02 {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.print("> 게임 횟수 입력: "); 
		int gameCount = scanner.nextInt();

		//      int [] lotto = new int[5*6];
		int [][] lotto = new int[gameCount][6];

		generateLottoNumbers(lotto);
		printLottoNumbers(lotto);

	} // main

	private static void generateLottoNumbers(int[][] lotto) {
		// 게임 횟수 만큼 로또 번호 생성 반복..
		for (int i = 0; i < lotto.length; i++) {
			generateOneLottoNumbers(lotto[i]);
		}

	}

	private static void generateOneLottoNumbers(int[] lotto) {       
		int index = 0;
		int n;
		while (index <= 5) {
			do {             
				n = (int)(Math.random()*45)+1;
			}while( isDuplicateLottoNumber(lotto, n, index) );

			lotto[index++] = n;

		} // while
	}

	public static boolean isDuplicateLottoNumber(int [] lotto, int n,int index){
		for (int i = 0; i < index; i++) {
			if( lotto[i] == n ) {
				return true;
			}
		} // for
		return false;
	}

	// Ex01.java  로또 번호 1게임 출력 함수
	private static void printOneLottoNumbers(int[] lotto) {

			System.out.printf("A 자 동 ");
			for (int i = 0; i < lotto.length; i++) {
				System.out.printf("%02d ", lotto[i]);
			}
			System.out.println();
		}
	

	private static void printLottoNumbers(int[][] lotto) {      
		Graphic2D.drawLine(23);      
		for (int i = 0; i < lotto.length; i++) {  // 행 크기
			printOneLottoNumbers(lotto[i]);
		} // for i       
		Graphic2D.drawLine(23);      
	}

	/* [1] 풀이
   private static void printLottoNumbers(int[][] lotto) {

      Graphic2D.drawLine(23);

      for (int i = 0; i < lotto.length; i++) {  // 행 크기
         System.out.printf("%c 자 동 ", 65+i);   
         for (int j = 0; j < lotto[i].length; j++) { // 열 크기
            System.out.printf("%02d ", lotto[i][j]);
         }
         System.out.println();
      } // for i 

      Graphic2D.drawLine(23);

   }
	 */

} // class










