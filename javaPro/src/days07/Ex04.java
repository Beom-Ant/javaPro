package days07;

import java.util.Arrays;

/**
 * @author beom
 * @date 2026. 12. 1. 오전 11:20:27
 * @subject  확장for문 == foreach문
 * @content 
 */
public class Ex04 {

	public static void main(String[] args) {
		
		/* [1] 배열에 값 대입하는 법
		int [] m = new int [3];
		m[1] = 67;
		m[2] = 83;
		m[0] = 14;
		
		int [] m = new int [] {67, 83, 14};
		
		int [] m = {67, 83, 14};
 		*/
		
		
		/* [2] 출력하는 법
		for (int i = 0; i < m.length; i++) {
			System.out.printf("m[%d]=%d\n", i, m[i]);		
		}
		==> m[0]=14  // m[1]=67  // m[2]=83
		
		System.out.println(Arrays.toString(m));
		==> [14, 67, 83]
		
		for (int x : m) {
			System.out.println(x);			
		}
		==> 14 // 67 // 83
		*/

	}

}
