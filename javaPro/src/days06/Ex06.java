package days06;

import java.util.Scanner;

/**
 * @author beom
 * @date 2026. 11. 30. 오후 4:07:21
 * @subject 가위 바위 보 게임 구현...
 * @content  1   2  3
 */

public class Ex06 {

	public static void main(String[] args) {
		
		String [] rpsArr = new String [3];
		rpsArr[0] = "가위";
		rpsArr[1] = "바위";
		rpsArr[2] = "보";
		
		Scanner scanner = new Scanner(System.in);

		int computer, user;
		
		computer = (int)(Math.random()*3)+1;
			
		System.out.print("> 뭐낼래? 가위(1)/ 바위(2) / 보(3)\n선택: ");
		user = scanner.nextInt();
		
//		System.out.printf("컴퓨터: %d , 사용자: %d\n", computer, user);
		System.out.printf("컴퓨터: %s , 사용자: %s\n", 
				rpsArr[computer-1], rpsArr[user-1]);
		
		switch (computer - user) {
		case 0:
			System.out.print("무승부입니다.");
			break;
		case 1:
			System.out.print("컴퓨터 승리!");
			break;
		case -2:
			System.out.print("컴퓨터 승리!");
			break;
		case -1:
			System.out.print("사용자 승리!");
			break;
		case 2:
			System.out.print("사용자 승리!");
			break;
		}

	}

}
