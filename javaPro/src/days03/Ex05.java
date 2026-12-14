package days03;

/**
 * @author beom
 * @date 2026. 11. 25. 오전 10:48:23
 * @subject 소수점 n번째 자리까지 출력되도록 지정하기
 * @content 
 */
public class Ex05 {

	public static void main(String[] args) {
		
//      System.out.printf("%(10f\n", -100);
		
	// %[argument_index$][flags][width][.precision]conversion	
		// %conversion
	    //   %s
	    //   %c
	    //   %10d
	    //   %o
	    //   %x
	    //   %10.2f
		
		// [4]
		double money = 14387345.5787;
		System.out.printf("money: %,.2f\n", money);
		
		
		
		/* [3]		
		 - 정수 출력하는 함수 %d, %o, %x, %X
		int a = 10;
		System.out.printf("n: %d\n", a);
		System.out.printf("n: %o\n", a); // 기존 10진수를 8진수로 출력할 때 %o
		System.out.printf("n: %x\n", a); 
		System.out.printf("n: %X\n", a); 
		System.out.printf("n: %#o\n", a); 
		System.out.printf("n: %#x\n", a); 
		System.out.printf("n: %#X\n", a); 
		*/		
		
		
		/* [2]
		int tot = 278;
		System.out.printf("총점: %d\n",tot);
		System.out.printf("총점: [%d]\n",tot);
		System.out.printf("총점: [%10d]\n",tot); // 우측정렬 -> 총 10자리수로 만듦.
		System.out.printf("총점: [%010d]\n",tot); // 우측정렬 동일하나 빈칸은 0으로 채워넣음
		System.out.printf("총점: [%-10d]\n",tot); // 좌측정렬 -> 총 10자리수로 만듦.
		*/
				
		
		/* [1]
		double avg = 3.141592;
			System.out.printf("%.2f\n",avg);
			.2 => 소수점 2자리까지 들어감(반올림 적용됨)
		*/

	}

}
