package practice;

import java.util.Arrays;
import java.util.Iterator;

import com.util.Graphic2D;

public class Practice33 {

	public static void main(String[] args) {
		
		int [] lotto = new int [6]; // 로또 6개 값을 넣을 칸 배열
		generateLottoNumber(lotto);
		printLottoNumber(lotto);
		
		/*
		int index = 0; // 현재 지정 칸 번호 0~5
		int n; // 새로 뽑을 번호
		boolean same = false; // 중복값 확인용
		
		while (index <= 5) {
			do {
				same = false; // 처음, 그리고 돌아왔을 때 false로 지정하기 위함
				n = (int)(Math.random()*45)+1; // 1~45 정수 랜덤 뽑기
				System.out.println(n);
				for (int i = 0; i < index; i++) {
					if (lotto[i]==n) {
						same = true;
						break;
					}
				}
			} while (same);
			lotto[index] = n; // 첫 번째 번호니 중복될 일 없음. 바로 투입
			index++;
			System.out.println(Arrays.toString(lotto));
		}
		*/
		

	} // main
	
	public static void generateLottoNumber(int[] lotto) { // 번호 생성
		int index = 0; // 현재 지정 칸 번호 0~5
		int n; // 새로 뽑을 번호
		boolean same = false; // 중복값 확인용
		
		while (index <= 5) {
			do {
				same = false; // 처음, 그리고 돌아왔을 때 false로 지정하기 위함
				n = (int)(Math.random()*45)+1; // 1~45 정수 랜덤 뽑기
				System.out.println(n);
				for (int i = 0; i < index; i++) {
					if (lotto[i]==n) {
						same = true;
						break;
					} // if
				} // for
			} while (same); // do
			lotto[index] = n; // 첫 번째 번호니 중복될 일 없음. 바로 투입
			index++;
		}
	} 
	
	public static void printLottoNumber(int[] lotto) { // 번호 출력
		Graphic2D.drawLine(22);
		System.out.printf("A 자 동 ");
		for (int i = 0; i < lotto.length; i++) {
			System.out.printf("%02d ", lotto[i]);
		}
		System.out.println();
		Graphic2D.drawLine(22);
	}

} // class
