package days12;

/**
 * @author beom
 * @date 2026. 12. 8. 오후 5:09:17
 * @subject 
 * @content 
 */
public class Ex09 {
	
	public static void main(String[] args) {
		// [클래스 배열 설명]
//		int kor = 90;
//		System.out.println( kor );
		
		
//		int [] kors = new int[3];
//		kors[0] = 80;
//		kors[1] = 75;
//		kors[2] = 55;
		
		//배열 초기화
		int [] kors = { 80, 75, 55 };
		
//		System.out.println( kors[0] );
//		System.out.println( kors[1] );
//		System.out.println( kors[2] );
		
		for (int i = 0; i < kors.length; i++) {
			System.out.println(kors[i]);
		}
		
	} // main

} // class
