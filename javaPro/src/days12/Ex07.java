package days12;

import java.util.Iterator;

/**
 * @author beom
 * @date 2026. 12. 8. 오후 2:32:55
 * @subject 가변 길이 매개변수
 * @content 
 */
public class Ex07 {

	public static void main(String[] args) {
		Ex07 obj = new Ex07();
		
		System.out.println(obj.sum(1,2));
		System.out.println(obj.sum(1, 2, 3));
		
		int [] x = {3,4,8,7,8,6,5,1,8,4,4,9,7,8,1,2,3,5,7,8,9,5,1,2,3,5,7,8,6,5,1,2,6,8,7,9,5,19};
		System.out.println(obj.sum(x));
				
	} // main
	public int sum (int...m) { // 가변 배열 ▶ m[0], m[1], m[2], ... , m[∞]
		int result = 0;
		for (int i = 0; i < m.length; i++) {
			result += m[i];			
		}
		return result;
	}
	/*
	public int sum(int a, int b) {
		return a + b;
	}
	public int sum(int a, int b, int c) {
		return a + b + c; 
	}
	public int sum(int [] m) {  // 가변길이 매개변수 
		int result = 0;
		for (int i = 0; i < m.length; i++) {
			result += i;
		}
		return result;
	}
	*/
} // class
