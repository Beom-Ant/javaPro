package days06;

import java.util.Arrays;

public class Ex04_04 {

	public static void main(String[] args) {
		
		int [] scores = new int [15];
		
		for (int i = 0; i < scores.length; i++) {
			scores[i] = (int)(Math.random()*101);
//			System.out.printf("scores[%d]=%d\n",i, scores[i]);			
		} // for

		
		// scores 배열 출력 코딩
		System.out.println(Arrays.toString(scores));
		int max = scores[0];
		
		for (int i = 0; i < scores.length; i++) {
			max = Math.max(max, scores[i]);
			
		}
		System.out.println(max);
		
	} // main

} // class
