package practice;

import java.util.Scanner;

public class Practice25 {

	public static void main(String[] args) {

		int [] nums = new int [5];		
		Scanner scanner = new Scanner(System.in);

		char flag = 'c';


		for (int i = 0; i < nums.length; i++) {
			if(flag == 'd') {
				System.out.print("> 0~100 사이의 정수만 입력하시오.\n");
			}
			System.out.print("> 숫자를 입력하시오: ");
			nums[i] = scanner.nextInt();
			flag = 'd';
		}

		int max = nums[0];

		for (int i = 1; i < nums.length; i++) {
			if(nums[i] > max) {
				max = nums[i];
			}
		} 
		System.out.println(max);
	}

}
