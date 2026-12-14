package days09;

/**
 * @author beom
 * @date 2026. 12. 3. 오후 3:47:48
 * @subject 
 * @content 
 */

public class Ex05 {

	public static void main(String[] args) {

		/*
		// 1차원 배열
		int [] m = new int [8];
	
		// 배열의 크기
		System.out.println(m.length);
		
		for (int i = 0; i < m.length; i++) {
			System.out.printf("m[%d]=%d ", i, m[i]);
		}
		*/
		
		// 2차원 배열
		int [][] m = new int [4][2];
		
		// 배열의 크기
		System.out.println(m.length); // 행 크기 -> 4
		
		System.out.println(m[0].length); // 각 행의 열 갯수 -> 2
		System.out.println(m[1].length); // 각 행의 열 갯수 -> 2
		System.out.println(m[2].length); // 각 행의 열 갯수 -> 2
		System.out.println(m[3].length); // 각 행의 열 갯수 -> 2
		
		for (int i = 0; i < m.length; i++) { // 행 값
			for (int j = 0; j < m[i].length; j++) { // 열 값
				System.out.printf("m[%d][%d]=%d ", i, j, m[i][j]);
				
			}
			System.out.println();
		}
		
		

	} // main

} // class
