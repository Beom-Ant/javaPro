package days06;

import java.util.Arrays;

public class Ex07_04 {

	public static void main(String[] args) {
		
		int [] lotto = new int [6];
		int index = 0;
		int n;
		boolean same = false;
		
		while (index <= 5) {
			do {
				same = false;
				n = (int)(Math.random()*45)+1;
				System.out.println(n);
				for (int i = 0; i < index; i++) {
					if(lotto[i] == n) {
						same = true;
						break;
					}
				}
			} while(same);
			lotto[index] = n;
			index++;
			System.out.println(Arrays.toString(lotto));
			
		} // while

	}

}
