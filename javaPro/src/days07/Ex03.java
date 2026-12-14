package days07;

public class Ex03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// i=1, j=1,2,3,4
		// i=2, j=1,2,3,4
		// i=3, j=1,2,3,4
		// i=4, j=1,2,3,4
		
		for (int i = 1; i <= 10; i++) { // 행과 관련
			for (int j = 1; j <= 5; j++) { // 열과 관련
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
