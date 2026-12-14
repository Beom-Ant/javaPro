package days05;

public class Ex01_04 {

		public static void main(String[] args) {
			
			/*
			int i = 1;
			int sum = 0;
			
			while (i<=10) {
				sum += i;
				
				if(i<10) {
					System.out.printf("%d+", i);
				} else {
					System.out.printf("%d=%d\nend",i,sum);
				}i++;
			}
			*/
			
			int i = 10;
			int sum = 0;
			
			while (i>=1) {
				sum += i;
				
				if(i>1) {
					System.out.printf("%d+", i); 
				} else {
					System.out.printf("%d=%d\nend", i, sum);
				} i--;
			}
		}

}
