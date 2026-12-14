package practice;

public class Practice14 {

	public static void main(String[] args) {
		
		int sum = 0;
		
		for (int i = 1; i <= 15; i++) {
			sum += i;
			
			if(i<15) {
				System.out.printf("%d+", i);
			} else {
				System.out.printf("%d=%d\n", i, sum);
			}
			
			
		}
	}
}
