package days10;

public class Ex05_03 {

	public static void main(String[] args) {
		
		Point p = new Point();
		
		System.out.printf("[1] x=%d, y=%d\n", p.x, p.y);
		
		Ex05_03 ex = new Ex05_03();
		ex.swapXY( p );   // Call By Reference 배열
		
		System.out.printf("[2] x=%d, y=%d\n",  p.x, p.y);
		

	} // main
	
	
	private void swapXY(Point p) {
		int temp = p.x;
		p.x = p.y;
		p.y = temp;
		
	}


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

class Point{
	int x = 10;
	int y = 20;
}
