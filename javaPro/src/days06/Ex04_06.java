package days06;

import java.util.Arrays;

public class Ex04_06 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] nums = new int [30];
		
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
