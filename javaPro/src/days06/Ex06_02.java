package days06;

public class Ex06_02 {
	
	public static void main(String[] args) {
		int computer = 2;
		int user = 3;
		
		String [] rpsArr = new String [3];
		rpsArr[0] = "가위";
		rpsArr[1] = "바위";
		rpsArr[2] = "보";
		
		System.out.println("컴퓨터: " + rpsArr[computer-1]);
		System.out.println("사용자: " + rpsArr[user-1]);
	}

}
