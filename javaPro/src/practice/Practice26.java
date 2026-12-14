package practice;

import java.util.Arrays;

public class Practice26 {

	public static void main(String[] args) {

		int [] kors = new int[25];

		for (int i = 0; i < kors.length; i++) {
			kors[i] = (int)(Math.random()*101);
		}

		System.out.println(Arrays.toString(kors));

		int max = kors[0];

		for (int i = 1; i < kors.length; i++) {
			max = (Math.max(max, kors[i]));
		}

		System.out.println(max);
	}

}
