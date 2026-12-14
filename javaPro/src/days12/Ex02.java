package days12;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * @author beom
 * @date 2026. 12. 8. 오전 10:19:00
 * @subject 
 * @content 
 */
public class Ex02 {

	public static void main(String[] args) {
		
		Point p1 = new Point();
		p1.dispPoint();
		
		
		Point p2 = new Point(100, 200);
		p2.dispPoint();
		
		
		Point p3 = new Point(50);
		p3.dispPoint();
		
		Scanner scanner = new Scanner(System.in);
		ArrayList list = new ArrayList(16);
		
		
		System.out.println( " end. " );

	} // main

} // class
