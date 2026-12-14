package days10;

/**
 * @author beom
 * @date 2026. 12. 4. 오후 4:14:40
 * @subject 
 * @content 
 */

public class Ex05 {

	public static void main(String[] args) {

		int a = 10;
		int b = 20;
		System.out.printf("[1] a=%d, b=%d\n", a, b);

		Ex05 change = new Ex05();
		change.swapAB(a, b); // Call by Value
		// Call by Reference

		System.out.printf("[2] a=%d, b=%d\n", a, b);		

	} // main

	public void swapAB(int a, int b) { // swapAB 메서드에서 선언된 지역변수 int a, int b는 swapAB 메서드를 나가면 사라짐.
		int temp = a;
		a = b;
		b = temp;
	}


} // class
