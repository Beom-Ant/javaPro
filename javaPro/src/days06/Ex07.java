package days06;

import java.util.Arrays;

public class Ex07 {

	public static void main(String[] args) {
		
		int [] lotto = new int [6]; // 뽑을 로또 번호 수
		int index = 0; // 현재 칸
		int n; // 새로 뽑는 번호
		boolean same = false; 
		
		while(index <= 5) {
			do {
			same = false;
			n = (int)(Math.random()*45)+1;
			System.out.println(n);
			for (int i = 0; i < index; i++) {
				if(lotto[i] == n) {
					same=true;
					break;
				}
			} // for
			} while (same);
			lotto[index++] = n;
			System.out.println(Arrays.toString(lotto));
		}
		

	}

}
