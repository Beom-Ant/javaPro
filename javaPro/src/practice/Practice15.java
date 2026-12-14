package practice;

public class Practice15 {

	public static void main(String[] args) {
		
		int sum = 0;
		
		for (int i = 1; i <= 30; i++) {
			
			sum += i;
			
			if(i<30) {
				System.out.printf("%d+", i);
			} else {
				System.out.printf("%d=%d", i , sum);
			}
			
			
		}
	}
}
