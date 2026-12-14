package days06;

import java.util.Arrays;

public class Ex07_02 {

	public static void main(String[] args) {
		
		int [] lotto = new int [6];
		int n; // 새로 뽑는 번호
		boolean same = false; // 중복 숫자 표시용
		int index = 0; // 로또 칸
		
		while(index <= 5) {
			do {
				same=false;
				n = (int)(Math.random()*45)+1;
				System.out.println(n);
				for (int i = 0; i < index; i++) {
					if(lotto[i] == n)
					same = true;
					break;
				}
			} while(same);
			lotto[index] = n;
			index++;
			System.out.println(Arrays.toString(lotto));
		}

	}

}
