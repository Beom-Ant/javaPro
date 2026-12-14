package days10;

/**
 * @author beom
 * @date 2026. 12. 4. 오후 4:14:40
 * @subject 
 * @content 
 */

public class Ex05_02 {

public static void main(String[] args) {
		
		int [] m = {10, 20};
		
		System.out.printf("[1] x=%d, y=%d\n", m[0], m[1]);
		
		Ex05_02 ex = new Ex05_02();
		ex.swapXY( m );   // Call By Reference 배열
		
		System.out.printf("[2] x=%d, y=%d\n", m[0], m[1]);
		

	} // main
	
	
	private void swapXY(int[] m) {
		
		int temp = m[0];
		m[0] = m[1];
		m[1] = temp;
		
	}


	public void swapXY(int x, int y ) {
		System.out.printf("[s-1] x=%d, y=%d\n", x, y);
		int temp = x;
		x = y;
		y = temp;
		System.out.printf("[s-2] x=%d, y=%d\n", x, y);
	}
	
	
} // class
