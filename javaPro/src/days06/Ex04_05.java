package days06;

import java.util.Arrays;

public class Ex04_05 {

	public static void main(String[] args) {
		
		// 임의의 숫자 20개 도출
		int [] nums = new int [20];
		
		for (int i = 0; i < nums.length; i++) {
			nums[i] = (int)(Math.random()*101);
		}
		
		System.out.println(Arrays.toString(nums));
		
		int max = nums[0];
				
		for (int i = 1; i < nums.length; i++) {
			max = (Math.max(max, nums[i]));
		}
		
		System.out.println(max);

	}

}
