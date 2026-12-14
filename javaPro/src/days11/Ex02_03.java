package days11;

/**
 * @author beom
 * @date 2026. 12. 7. 오전 11:07:19
 * @subject 
 * @content 
 */
public class Ex02_03 {

	public static void main(String[] args) {
		Point p = new Point(); // 클래스명 객체명 = new 클래스명 ();
		p.x = 10; 
		p.y = 20;
		
		System.out.printf("[1] x=%d, y=%d\n", p.x , p.y);
		
		swapXY(p); // Call by Reference
		
		System.out.printf("[2] x=%d, y=%d\n", p.x, p.y);
	} // main

	public static void swapXY(Point p) {
		int temp = p.x;
		p.x = p.y;
		p.y = temp;		
	}

} // class

class Point {
	int x;
	int y;
}

