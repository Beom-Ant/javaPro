package days06;

public class Ex05 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [] lotto = new int [6];
		
		for (int i = 0; i <= 5; i++) {
			lotto[i] = (int)(Math.random()*45)+1;
			System.out.println(lotto[i]);
			
		}
		
		
	}

}
