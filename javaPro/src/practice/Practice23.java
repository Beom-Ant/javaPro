package practice;

// 구구단

public class Practice23 {

	public static void main(String[] args) {
		
		for (int l = 1; l <= 9; l++) {
			System.out.printf("[%d단]\t", l);
		}
		System.out.println();
		
		for (int i = 1; i <= 9; i++) {
			for (int j = 1; j <= 9; j++) {
				System.out.printf("%d*%d=%02d\t", j, i, i*j);
			}
			System.out.println();
			
		}

	}

}
